import Navbar from '@/components/Navbar'
import Link from 'next/link'

export default function Home() {
  return (
    <div className="min-h-screen">
      <Navbar />
      <main className="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
        <div className="px-4 py-6 sm:px-0">
          <div className="text-center">
            <h1 className="text-4xl font-bold text-green-600 mb-4">Welcome to Farmatta</h1>
            <p className="text-xl text-gray-600 mb-8">Connect farmers and buyers in a modern agricultural marketplace</p>
            
            <div className="flex justify-center space-x-4">
              <Link href="/login" className="btn-primary">Get Started</Link>
              <Link href="/register" className="btn-secondary">Sign Up</Link>
            </div>
          </div>
        </div>
      </main>
    </div>
  )
}
