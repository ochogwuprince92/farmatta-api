'use client'

import Link from 'next/link'
import { useState } from 'react'

export default function Navbar() {
  const [isMenuOpen, setIsMenuOpen] = useState(false)

  return (
    <nav className="bg-white shadow-lg">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex justify-between h-16">
          <div className="flex items-center">
            <Link href="/" className="flex items-center">
              <span className="text-2xl font-bold text-green-600">Farmatta</span>
            </Link>
          </div>
          
          <div className="hidden md:flex items-center space-x-4">
            <Link href="/dashboard" className="text-gray-700 hover:text-green-600">Dashboard</Link>
            <Link href="/crops" className="text-gray-700 hover:text-green-600">Crops</Link>
            <Link href="/land" className="text-gray-700 hover:text-green-600">Land</Link>
            <Link href="/marketplace" className="text-gray-700 hover:text-green-600">Marketplace</Link>
            <Link href="/transactions" className="text-gray-700 hover:text-green-600">Transactions</Link>
          </div>
        </div>
      </div>
    </nav>
  )
}
