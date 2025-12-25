'use client'

import { useState, useEffect } from 'react'
import { useRouter } from 'next/navigation'
import Navbar from '@/components/Navbar'
import { marketplaceAPI } from '@/lib/api'

export default function Marketplace() {
  const [listings, setListings] = useState([])
  const [loading, setLoading] = useState(true)
  const router = useRouter()

  useEffect(() => {
    const fetchListings = async () => {
      try {
        const token = localStorage.getItem('token')
        if (!token) {
          router.push('/login')
          return
        }

        const response = await marketplaceAPI.getAvailable()
        setListings(response.data)
      } catch (error) {
        console.error('Failed to fetch listings:', error)
      } finally {
        setLoading(false)
      }
    }

    fetchListings()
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
          <div className="flex justify-between items-center mb-6">
            <h1 className="text-3xl font-bold text-green-600">Marketplace</h1>
            <button className="btn-primary">Create Listing</button>
          </div>
          
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {listings.map((listing: any) => (
              <div key={listing.id} className="card">
                <h3 className="text-lg font-semibold text-gray-700 mb-2">{listing.cropType}</h3>
                <p className="text-gray-600 mb-2">Quantity: {listing.quantity} kg</p>
                <p className="text-gray-600 mb-2">Price: ${listing.pricePerKg}/kg</p>
                <p className="text-gray-600 mb-2">Location: {listing.location}</p>
                
                <div className="mb-4">
                  <span className="badge-available">Available</span>
                </div>
                
                <div className="flex space-x-2">
                  <button className="btn-primary flex-1">Buy Now</button>
                  <button className="btn-secondary flex-1">View Details</button>
                </div>
              </div>
            ))}
          </div>

          {listings.length === 0 && (
            <div className="text-center py-12">
              <p className="text-gray-600 mb-4">No listings available</p>
              <button className="btn-primary">Create First Listing</button>
            </div>
          )}
        </div>
      </main>
    </div>
  )
}
