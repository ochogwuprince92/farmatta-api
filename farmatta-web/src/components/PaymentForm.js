import React, { useState, useEffect } from 'react';
import Button from './Button';
import Badge from './Badge';
import Card from './Card';
import { initializePayment, processPaystackPayment, PAYSTACK_CONFIG } from '../utils/paystack';

const PaymentForm = ({ transactionId, amount, onSuccess, onError }) => {
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [status, setStatus] = useState('idle');
  const [paymentData, setPaymentData] = useState(null);

  useEffect(() => {
    if (transactionId && amount) {
      initializePaymentData();
    }
  }, [transactionId, amount]);

  const initializePaymentData = async () => {
    try {
      setLoading(true);
      setError(null);
      setStatus('initializing');

      const paymentRequest = {
        transactionId,
        amount,
        currency: PAYSTACK_CONFIG.currency,
        paymentMethod: 'CARD'
      };

      const response = await initializePayment(paymentRequest);
      setPaymentData(response);
      setStatus('ready');
    } catch (err) {
      setError(err.message);
      setStatus('error');
      onError?.(err);
    } finally {
      setLoading(false);
    }
  };

  const handlePayment = () => {
    if (!paymentData) return;

    try {
      setLoading(true);
      setError(null);
      setStatus('processing');

      const paystackData = {
        email: 'customer@farmatta.com',
        amount: amount,
        reference: paymentData.reference || `TXN_${transactionId}_${Date.now()}`
      };

      processPaystackPayment(
        paystackData,
        (response) => {
          setStatus('success');
          onSuccess?.(response);
        },
        () => {
          setStatus('ready');
          setLoading(false);
        },
        (error) => {
          setError(error.message || 'Payment failed');
          setStatus('error');
          onError?.(error);
          setLoading(false);
        }
      );
    } catch (err) {
      setError(err.message);
      setStatus('error');
      onError?.(err);
      setLoading(false);
    }
  };

  const getStatusBadge = () => {
    const statusConfig = {
      idle: { variant: 'secondary', text: 'Ready to Pay' },
      initializing: { variant: 'info', text: 'Initializing...' },
      ready: { variant: 'success', text: 'Ready to Pay' },
      processing: { variant: 'warning', text: 'Processing...' },
      success: { variant: 'success', text: 'Payment Successful!' },
      failed: { variant: 'danger', text: 'Payment Failed' },
      error: { variant: 'danger', text: 'Error' }
    };

    const config = statusConfig[status] || statusConfig.idle;
    return <Badge variant={config.variant}>{config.text}</Badge>;
  };

  return (
    <Card className="max-w-md mx-auto">
      <div className="mb-6">
        <h2 className="text-2xl font-bold text-gray-900 mb-2">Secure Payment</h2>
        <p className="text-gray-600">
          Complete your payment of {PAYSTACK_CONFIG.currency} {amount?.toFixed(2)}
        </p>
      </div>

      <div className="mb-6">
        {getStatusBadge()}
      </div>

      {error && (
        <div className="mb-4 p-4 bg-red-50 border border-red-200 rounded-lg">
          <p className="text-red-800 text-sm">{error}</p>
        </div>
      )}

      <div className="space-y-6">
        <div className="p-4 bg-gray-50 rounded-lg">
          <div className="flex items-center justify-between">
            <span className="text-gray-600">Payment Method:</span>
            <div className="flex items-center">
              <svg className="w-6 h-6 text-green-600 mr-2" fill="currentColor" viewBox="0 0 24 24">
                <path d="M20 4H4c-1.11 0-1.99.89-1.99 2L2 18c0 1.11.89 2 2 2h16c1.11 0 2-.89 2-2V6c0-1.11-.89-2-2-2zm0 14H4v-6h16v6zm0-10H4V6h16v2z"/>
              </svg>
              <span className="font-medium">Paystack</span>
            </div>
          </div>
        </div>

        <Button
          onClick={handlePayment}
          disabled={loading || status === 'success' || status === 'processing'}
          loading={loading}
          variant="primary"
          size="lg"
          className="w-full"
        >
          {status === 'success' ? 'Payment Complete' : `Pay ${PAYSTACK_CONFIG.currency} ${amount?.toFixed(2)}`}
        </Button>
      </div>

      <div className="mt-6 text-center">
        <p className="text-xs text-gray-500">
          <svg className="inline-block w-4 h-4 mr-1" fill="currentColor" viewBox="0 0 20 20">
            <path fillRule="evenodd" d="M5 9V7a5 5 0 0110 0v2a2 2 0 012 2v5a2 2 0 01-2 2H5a2 2 0 01-2-2v-5a2 2 0 012-2zm8-2v2H7V7a3 3 0 016 0z" clipRule="evenodd" />
          </svg>
          Secured by Paystack
        </p>
      </div>
    </Card>
  );
};

export default PaymentForm;
