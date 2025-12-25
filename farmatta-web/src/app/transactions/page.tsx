'use client'

import { useState, useEffect } from 'react'
import { useRouter } from 'next/navigation'
import Navbar from '@/components/Navbar'
import { transactionAPI } from '@/lib/api'

export default function Transactions() {
  const [transactions, setTransactions] = useState([])
  const [loading, setLoading] = useState(true)
  const router = useRouter()

  useEffect(() => {
    const fetchTransactions = async () => {
      try {
        const token = localStorage.getItem('token')
        if (!token) {
          router.push('/login')
          return
        }

        const response = await transactionAPI.getMyTransactions()
        setTransactions(response.data)
      } catch (error) {
        console.error('Failed to fetch transactions:', error)
      } finally {
        setLoading(false)
      }
    }

    fetchTransactions()
  }, [router])

  if (loading) {
    return (
      <div className="min-h-screen">
        <Navbar />
        <div className="flex justify-center items-center h-64">
          <div className="text-green-600">Loading...</div>
        </div>
      </div>
    )
  }

  return (
    <div className="min-h-screen">
      <Navbar />
      <main className="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
        <div className="px-4 py-6 sm:px-0">
          <h1 className="text-3xl font-bold text-green-600 mb-6">Transactions</h1>
          
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {transactions.map((transaction: any) => (
              <div key={transaction.id} className="card">
                <h3 className="text-lg font-semibold text-gray-700 mb-2">
                  {transaction.cropType}
                </h3>
                <p className="text-gray-600 mb-2">Quantity: {transaction.quantity} kg</p>
                <p className="text-gray-600 mb-2">Total: ${transaction.totalAmount}</p>
                <p className="text-gray-600 mb-2">Date: {new Date(transaction.transactionDate).toLocaleDateString()}</p>
                
                <div className="mb-4">
                  <span className={`badge-${transaction.status.toLowerCase()}`}>
                    {transaction.status}
                  </span>
                </div>
                
                <div className="flex space-x-2">
                  <button className="btn-secondary flex-1">View Details</button>
                  {transaction.status === 'PENDING' && (
                    <button className="btn-primary flex-1">Complete</button>
                  )}
                </div>
              </div>
            ))}
          </div>

          {transactions.length === 0 && (
            <div className="text-center py-12">
              <p className="text-gray-600 mb-4">No transactions found</p>
              <button className="btn-primary">Browse Marketplace</button>
            </div>
          )}
        </div>
      </main>
    </div>
  )
}
