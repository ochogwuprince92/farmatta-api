'use client'

import { useState, useEffect } from 'react'
import { useRouter } from 'next/navigation'
import Navbar from '@/components/Navbar'
import { cropAPI, landAPI, marketplaceAPI, transactionAPI } from '@/lib/api'

export default function Dashboard() {
  const [stats, setStats] = useState({
    totalCrops: 0,
    activeListings: 0,
    landPlots: 0,
    transactions: 0
  })
  const [loading, setLoading] = useState(true)
  const router = useRouter()

  useEffect(() => {
    const fetchStats = async () => {
      try {
        const token = localStorage.getItem('token')
        if (!token) {
          router.push('/login')
          return
        }

        const [crops, listings, land, transactions] = await Promise.all([
          cropAPI.getMyCrops(),
          marketplaceAPI.getMyListings(),
          landAPI.getMyLand(),
          transactionAPI.getMyTransactions()
        ])

        setStats({
          totalCrops: crops.data.length,
          activeListings: listings.data.filter((l: any) => l.status === 'AVAILABLE').length,
          landPlots: land.data.length,
          transactions: transactions.data.length
        })
      } catch (error) {
        console.error('Failed to fetch stats:', error)
      } finally {
        setLoading(false)
      }
    }

    fetchStats()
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
          <h1 className="text-3xl font-bold text-green-600 mb-6">Dashboard</h1>
          
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-8">
            <div className="card">
              <h3 className="text-lg font-semibold text-gray-700 mb-2">Total Crops</h3>
              <p className="text-3xl font-bold text-green-600">{stats.totalCrops}</p>
            </div>
            
            <div className="card">
              <h3 className="text-lg font-semibold text-gray-700 mb-2">Active Listings</h3>
              <p className="text-3xl font-bold text-blue-600">{stats.activeListings}</p>
            </div>
            
            <div className="card">
              <h3 className="text-lg font-semibold text-gray-700 mb-2">Land Plots</h3>
              <p className="text-3xl font-bold text-yellow-600">{stats.landPlots}</p>
            </div>
            
            <div className="card">
              <h3 className="text-lg font-semibold text-gray-700 mb-2">Transactions</h3>
              <p className="text-3xl font-bold text-purple-600">{stats.transactions}</p>
            </div>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
            <div className="card">
              <h3 className="text-xl font-semibold text-gray-700 mb-4">Quick Actions</h3>
              <div className="space-y-3">
                <button className="btn-primary w-full">Add New Crop</button>
                <button className="btn-primary w-full">Add Land Plot</button>
                <button className="btn-primary w-full">Create Listing</button>
              </div>
            </div>
            
            <div className="card">
              <h3 className="text-xl font-semibold text-gray-700 mb-4">Recent Activity</h3>
              <div className="text-gray-600">
                <p>No recent activity</p>
              </div>
            </div>
          </div>
        </div>
      </main>
    </div>
  )
}
