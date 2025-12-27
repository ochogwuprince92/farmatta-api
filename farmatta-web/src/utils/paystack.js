export const PAYSTACK_CONFIG = {
  apiEndpoint: process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080/api',
  currency: 'NGN',
  publicKey: process.env.NEXT_PUBLIC_PAYSTACK_PUBLIC_KEY
};

export const initializePayment = async (paymentData) => {
  try {
    const token = localStorage.getItem('token');
    const response = await fetch(`${PAYSTACK_CONFIG.apiEndpoint}/payments/initiate`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`
      },
      body: JSON.stringify(paymentData)
    });

    if (!response.ok) {
      const error = await response.json();
      throw new Error(error.message || 'Payment initialization failed');
    }

    return await response.json();
  } catch (error) {
    console.error('Payment initialization error:', error);
    throw error;
  }
};

export const processPaystackPayment = (paymentData, onSuccess, onClose, onError) => {
  if (typeof window === 'undefined') {
    return;
  }

  const handler = window.PaystackPop.setup({
    key: PAYSTACK_CONFIG.publicKey,
    email: paymentData.email || 'customer@farmatta.com',
    amount: paymentData.amount * 100, // Paystack uses amount in kobo (cents)
    currency: PAYSTACK_CONFIG.currency,
    ref: paymentData.reference,
    callback: (response) => {
      onSuccess(response);
    },
    onClose: () => {
      onClose();
    }
  });

  handler.openIframe();
};
