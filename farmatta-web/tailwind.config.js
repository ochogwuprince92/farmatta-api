/** @type {import("tailwindcss").Config} */
module.exports = {
  content: [
    "./src/pages/**/*.{js,ts,jsx,tsx,mdx}",
    "./src/components/**/*.{js,ts,jsx,tsx,mdx}",
    "./src/app/**/*.{js,ts,jsx,tsx,mdx}",
  ],
  theme: {
    extend: {
      colors: {
        primary: "#28a745",
        "primary-dark": "#218838",
        secondary: "#f1f5f0",
        "secondary-dark": "#e9f3ea",
      },
    },
  },
  plugins: [],
}
