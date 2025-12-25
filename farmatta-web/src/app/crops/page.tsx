'use client'

import { useState, useEffect } from 'react'
import { useRouter } from 'next/navigation'
import Navbar from '@/components/Navbar'
import { cropAPI } from '@/lib/api'

export default function Crops() {
  const [crops, setCrops] = useState([])
  const [loading, setLoading] = useState(true)
  const router = useRouter()

  useEffect(() => {
    const fetchCrops = async () => {
      try {
        const token = localStorage.getItem('token')
        if (!token) {
          router.push('/login')
          return
        }

        const response = await cropAPI.getMyCrops()
        setCrops(response.data)
      } catch (error) {
        console.error('Failed to fetch crops:', error)
      } finally {
        setLoading(false)
      }
    }

    fetchCrops()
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
            <h1 className="text-3xl font-bold text-green-600">My Crops</h1>
            <button className="btn-primary">Add New Crop</button>
          </div>
          
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {crops.map((crop: any) => (
              <div key={crop.id} className="card">
                <h3 className="text-lg font-semibold text-gray-700 mb-2">{crop.cropType}</h3>
                <p className="text-gray-600 mb-2">Growth Stage: {crop.growthStage}</p>
                <p className="text-gray-600 mb-2">Health: {crop.healthStatus}</p>
                <p className="text-gray-600 mb-4">Planted: {new Date(crop.plantingDate).toLocaleDateString()}</p>
                
                <div className="flex space-x-2">
                  <button className="btn-secondary flex-1">Edit</button>
                  <button className="btn-secondary flex-1">Delete</button>
                </div>
              </div>
            ))}
          </div>

          {crops.length === 0 && (
            <div className="text-center py-12">
              <p className="text-gray-600 mb-4">No crops found</p>
              <button className="btn-primary">Add Your First Crop</button>
            </div>
          )}
        </div>
      </main>
    </div>
  )
}
