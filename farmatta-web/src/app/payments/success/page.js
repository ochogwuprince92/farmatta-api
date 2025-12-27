'use client';

import { useState, useEffect, Suspense } from 'react';
import { useSearchParams } from 'next/navigation';
import Button from '../../../components/Button';
import Card from '../../../components/Card';
import Badge from '../../../components/Badge';

function SuccessContent() {
  const searchParams = useSearchParams();
  const [paymentData, setPaymentData] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const paymentId = searchParams.get('payment_id');
    const transactionId = searchParams.get('transaction_id');

    if (paymentId && transactionId) {
      setPaymentData({
        paymentId,
        transactionId: parseInt(transactionId),
        timestamp: new Date().toISOString()
      });
      setLoading(false);
    }
  }, [searchParams]);

  const handleViewTransactions = () => {
    window.location.href = '/transactions';
  };

  const handleReturnToDashboard = () => {
    window.location.href = '/dashboard';
  };

  if (loading) {
    return (
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-green-600 mx-auto mb-4"></div>
          <p className="text-gray-600">Loading payment confirmation...</p>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-gray-50 py-12 px-4 sm:px-6 lg:px-8">
      <div className="max-w-2xl mx-auto">
        <div className="text-center mb-8">
          <div className="mx-auto w-16 h-16 bg-green-100 rounded-full flex items-center justify-center mb-4">
            <svg className="w-8 h-8 text-green-600" fill="currentColor" viewBox="0 0 20 20">
              <path fillRule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-9.293a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clipRule="evenodd" />
            </svg>
          </div>
          
          <h1 className="text-3xl font-bold text-gray-900 mb-2">Payment Successful!</h1>
          <p className="text-gray-600">Your transaction has been completed successfully</p>
        </div>

        <Card className="mb-8">
          <div className="text-center mb-6">
            <Badge variant="success" size="lg">Payment Confirmed</Badge>
          </div>

          <div className="space-y-4">
            <div className="flex justify-between py-3 border-b">
              <span className="text-gray-600">Payment ID:</span>
              <span className="font-medium">{paymentData.paymentId}</span>
            </div>
            
            <div className="flex justify-between py-3 border-b">
              <span className="text-gray-600">Transaction ID:</span>
              <span className="font-medium">#{paymentData.transactionId}</span>
            </div>
            
            <div className="flex justify-between py-3 border-b">
              <span className="text-gray-600">Status:</span>
              <Badge variant="success">Completed</Badge>
            </div>
            
            <div className="flex justify-between py-3">
              <span className="text-gray-600">Date:</span>
              <span className="font-medium">
                {new Date(paymentData.timestamp).toLocaleDateString('en-US', {
                  year: 'numeric',
                  month: 'long',
                  day: 'numeric',
                  hour: '2-digit',
                  minute: '2-digit'
                })}
              </span>
            </div>
          </div>

          <div className="mt-6 p-4 bg-blue-50 rounded-lg">
            <div className="flex items-start">
              <svg className="w-5 h-5 text-blue-600 mr-2 mt-0.5" fill="currentColor" viewBox="0 0 20 20">
                <path fillRule="evenodd" d="M18 10a8 8 0 11-16 0 8 8 0 0116 0zm-7-4a1 1 0 11-2 0 1 1 0 012 0zM9 9a1 1 0 000 2v3a1 1 0 001 1h1a1 1 0 100-2v-3a1 1 0 00-1-1H9z" clipRule="evenodd" />
              </svg>
              <div>
                <h4 className="text-blue-800 font-medium mb-1">What's Next?</h4>
                <p className="text-blue-700 text-sm">
                  You will receive a confirmation email shortly. The farmer has been notified of your purchase and will prepare your order for delivery.
                </p>
              </div>
            </div>
          </div>
        </Card>

        <div className="grid md:grid-cols-2 gap-4">
          <Button
            onClick={handleViewTransactions}
            variant="outline"
            size="lg"
            className="w-full"
          >
            View Transactions
          </Button>
          
          <Button
            onClick={handleReturnToDashboard}
            variant="primary"
            size="lg"
            className="w-full"
          >
            Return to Dashboard
          </Button>
        </div>

        <div className="mt-8 text-center">
          <p className="text-gray-500 text-sm">
            Thank you for using Farmatta! If you have any questions, please contact our support team.
          </p>
        </div>
      </div>
    </div>
  );
}

export default function SuccessPage() {
  return (
    <Suspense fallback={
      <div className="min-h-screen bg-gray-50 flex items-center justify-center">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-green-600 mx-auto mb-4"></div>
          <p className="text-gray-600">Loading...</p>
        </div>
      </div>
    }>
      <SuccessContent />
    </Suspense>
  );
}
