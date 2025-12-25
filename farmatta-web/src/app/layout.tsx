import './globals.css'
import { Inter } from 'next/font/google'

const inter = Inter({ subsets: ['latin'] })

export const metadata = {
  title: 'Farmatta - Agricultural Marketplace',
  description: 'Connect farmers and buyers in a modern agricultural marketplace',
}

export default function RootLayout({
  children,
}: {
  children: React.ReactNode
}) {
  return (
    <html lang="en">
      <body className={inter.className}>
        <div className="min-h-screen bg-gradient-to-br from-green-50 to-green-100">
          {children}
        </div>
      </body>
    </html>
  )
}
