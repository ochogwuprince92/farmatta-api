# Payment Integration Setup Guide

## Configuration Requirements

### 1. Stripe Configuration
Add the following to your `application.properties` or `application.yml`:

```properties
# Stripe Configuration
stripe.secret.key=sk_test_your_stripe_secret_key_here
stripe.webhook.secret=whsec_your_webhook_secret_here

# Payment Configuration
payment.default.currency=NGN
payment.minimum.amount=100
```

### 2. Database Migration
The payment table will be automatically created by the migration script:
`src/main/resources/db/migration/V1__Create_Payment_Table.sql`

### 3. Webhook Setup
Configure your Stripe webhook to send events to:
`POST /api/payments/webhook`

Required webhook events:
- `payment_intent.succeeded`
- `payment_intent.payment_failed`
- `payment_intent.canceled`

## API Endpoints

### Initiate Payment
```http
POST /api/payments/initiate
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "transactionId": 123,
  "amount": 5000.00,
  "currency": "NGN",
  "paymentMethod": "CARD"
}
```

### Get Payment Details
```http
GET /api/payments/{paymentId}
Authorization: Bearer <jwt_token>
```

### Get Full Payment Details
```http
GET /api/payments/{paymentId}/full
Authorization: Bearer <jwt_token>
```

### Stripe Webhook
```http
POST /api/payments/webhook
Stripe-Signature: <stripe_signature>
Content-Type: application/json
```

## Security Notes
- All payment endpoints require JWT authentication
- Only BUYER and FARMER roles can access payment endpoints
- Webhook endpoint validates Stripe signatures
- Amount validation prevents zero/negative payments

## Integration Flow
1. Create transaction via existing transaction API
2. Initiate payment with transaction ID
3. Use client secret with Stripe frontend SDK
4. Stripe sends webhook events to update payment status
5. Transaction status automatically updates on successful payment
