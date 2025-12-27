# Stripe Frontend Integration - Farmatta

## Setup Instructions

### 1. Install Dependencies
```bash
npm install stripe @stripe/stripe-js
```

### 2. Environment Configuration
Create `.env.local` file with:
```
NEXT_PUBLIC_STRIPE_PUBLISHABLE_KEY=pk_test_your_stripe_publishable_key_here
NEXT_PUBLIC_API_URL=http://localhost:8080/api
```

### 3. Package.json Update
Add these dependencies to your package.json:
```json
{
  "dependencies": {
    "stripe": "^16.12.0",
    "@stripe/stripe-js": "^4.1.0"
  }
}
```

## Created Files

### Components
- `src/components/PaymentForm.js` - Main payment form with Stripe Elements
- `src/components/Button.js` - Reusable button component
- `src/components/Badge.js` - Status badge component  
- `src/components/Card.js` - Card container component

### Pages
- `src/app/payments/checkout/page.js` - Checkout page with payment form
- `src/app/payments/success/page.js` - Payment success confirmation page

### Utils
- `src/utils/stripe.js` - Stripe client setup and API utilities

## Usage

### Checkout Page
Navigate to: `/payments/checkout?transactionId=123&amount=5000&productName=Fresh%20Tomatoes`

### Payment Flow
1. User visits checkout page with transaction details
2. PaymentForm initializes Stripe PaymentIntent via backend
3. User enters card details using Stripe Elements
4. Payment is confirmed using Stripe's secure API
5. User is redirected to success page on completion

### Integration Points
- Backend endpoint: `POST /api/payments/initiate`
- JWT authentication required for all payment requests
- Webhook handling for real-time payment status updates

## Features
- Secure Stripe Elements integration
- Real-time payment status updates
- Mobile-responsive design
- Green farm-themed UI
- Error handling and loading states
- Transaction status synchronization

## Security
- All sensitive card data handled by Stripe Elements
- JWT authentication for API requests
- Webhook signature verification
- HTTPS required for production
