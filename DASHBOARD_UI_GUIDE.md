# Employee Dashboard - UI Components & Layouts

## Page Layouts Overview

### 1. Login Page
```
┌─────────────────────────────────────────┐
│                                         │
│         User Login                      │
│         ───────────                     │
│                                         │
│    Username: [____________]             │
│                                         │
│    Password: [____________]             │
│                                         │
│    [    Login Button    ]               │
│                                         │
│    No account? Sign up                  │
│                                         │
└─────────────────────────────────────────┘
```

### 2. Main Dashboard Page
```
┌──────────────────────────────────────────────────────────────────┐
│  [Logout]                                                         │
│                                                                   │
│                  What would you like to manage?                   │
│                   Select an option to get started                 │
│                                                                   │
│                     Welcome, username                             │
│                                                                   │
│  ┌─────────────────────┐    ┌─────────────────────┐             │
│  │                     │    │                     │             │
│  │      👥 EMPLOYEES   │    │   🧴 PRODUCTS      │             │
│  │                     │    │                     │             │
│  │ View, add, edit and │    │ Add, view and      │             │
│  │ manage employee     │    │ manage perfume     │             │
│  │ records.            │    │ products.          │             │
│  │                     │    │                     │             │
│  └─────────────────────┘    └─────────────────────┘             │
│                                                                   │
└──────────────────────────────────────────────────────────────────┘
```

### 3. Product Management Page
```
┌──────────────────────────────────────────────────────────────────┐
│ 🧴 Product Management    [← Back]  [Logout]                      │
│                                                                   │
├──────────────────────────┬──────────────────────────────────────┤
│                          │                                      │
│  Add New Product         │  Product List (5)                   │
│  ─────────────────       │  ─────────────────                  │
│                          │                                      │
│  Product Name:           │  ┌──────────┐  ┌──────────┐        │
│  [____________]          │  │ Image    │  │ Image    │        │
│                          │  │          │  │          │        │
│  Tagline:                │  │ Product  │  │ Product  │        │
│  [____________]          │  │ Details  │  │ Details  │        │
│                          │  │          │  │          │        │
│  Price (₹):              │  │ [Delete] │  │ [Delete] │        │
│  [____________]          │  └──────────┘  └──────────┘        │
│                          │                                      │
│  Image URL:              │  ┌──────────┐  ┌──────────┐        │
│  [____________]          │  │ Image    │  │ Image    │        │
│                          │  │          │  │          │        │
│  Notes:                  │  │ Product  │  │ Product  │        │
│  [____________]          │  │ Details  │  │ Details  │        │
│  [____________]          │  │          │  │          │        │
│                          │  │ [Delete] │  │ [Delete] │        │
│  [+ Add Product]         │  └──────────┘  └──────────┘        │
│                          │                                      │
└──────────────────────────┴──────────────────────────────────────┘
```

### 4. Employee Management Page
```
┌──────────────────────────────────────────────────────────────────┐
│ 👥 Employee Management   [← Back]  [Logout]                      │
│                                                                   │
│ ┌─────────────────────────────────────────────────────────────┐ │
│ │  Add New Employee                                           │ │
│ │  ─────────────────                                          │ │
│ │                                                              │ │
│ │  Full Name: [_____________]  Email: [______________]       │ │
│ │                                                              │ │
│ │  Contact: [_____________]    Position: [Select ▼]         │ │
│ │                                                              │ │
│ │  Age: [_____________]        Address: [______________]     │ │
│ │                                                              │ │
│ │  [+ Add Employee]                                           │ │
│ │                                                              │ │
│ └─────────────────────────────────────────────────────────────┘ │
│                                                                   │
│ ┌─────────────────────────────────────────────────────────────┐ │
│ │  Employee Records                                           │ │
│ │  ─────────────────                                          │ │
│ │  📌 Note: Employee list coming soon                        │ │
│ │                                                              │ │
│ └─────────────────────────────────────────────────────────────┘ │
│                                                                   │
│ ┌─────────────────────────────────────────────────────────────┐ │
│ │  Logged In Employee                                         │ │
│ │  You are logged in as: username                            │ │
│ │                                                              │ │
│ └─────────────────────────────────────────────────────────────┘ │
│                                                                   │
└──────────────────────────────────────────────────────────────────┘
```

## Product Card Component

### Desktop View
```
┌────────────────────────┐
│   Product Image        │  Height: 150px
│   (or 🧴 icon)         │
├────────────────────────┤
│ Product Name           │
│ Tagline Category       │
│                        │
│ ₹ 1500                 │
│                        │
│ Product description    │
│ shown here...          │
│                        │
│ [🗑️ Delete Button]     │
│                        │
└────────────────────────┘
```

### Mobile View
```
┌──────────────┐
│Product Image │
│  (or icon)   │
├──────────────┤
│Product Name  │
│Tagline       │
│₹ 1500        │
│Description   │
│[🗑️ Delete]   │
└──────────────┘
```

## Form Components

### Product Form Fields
```
┌─ Product Name ──────────────────┐
│ [Product name here]             │
│ Placeholder: e.g., Lavender Bliss│
└─────────────────────────────────┘

┌─ Title / Tagline ───────────────┐
│ [Tagline here]                  │
│ Placeholder: e.g., Fresh & Calm │
└─────────────────────────────────┘

┌─ Price (₹) ─────────────────────┐
│ [1500]                          │
│ Placeholder: e.g., 1500         │
└─────────────────────────────────┘

┌─ Product Image URL ─────────────┐
│ [https://example.com/img.jpg]   │
│ Placeholder: https://...jpg     │
└─────────────────────────────────┘

┌─ Notes / Description ───────────┐
│ [Product features...]           │
│ [ingredients...]                │
│ [usage instructions...]         │
│ Multiline textarea              │
└─────────────────────────────────┘

┌──────────────────┐
│ + Add Product    │
│ [Submit Button]  │
└──────────────────┘
```

### Employee Form Fields
```
┌─ Full Name ─────────────────────┐
│ [Employee name]                 │
│ Required field                  │
└─────────────────────────────────┘

┌─ Email Address ─────────────────┐
│ [email@example.com]             │
│ Email validation enabled        │
└─────────────────────────────────┘

┌─ Contact Number ────────────────┐
│ [+91-9876543210]                │
│ Phone format validation         │
└─────────────────────────────────┘

┌─ Position ──────────────────────┐
│ [Select Position ▼]             │
│ • Manager                       │
│ • Sales Executive               │
│ • Product Specialist            │
│ • Customer Support              │
│ • Inventory Manager             │
│ • Marketing Executive           │
│ • Other                         │
└─────────────────────────────────┘

┌─ Age ───────────────────────────┐
│ [28]                            │
│ Optional field                  │
└─────────────────────────────────┘

┌─ Address ───────────────────────┐
│ [123 Main St, City, Country]    │
│ Optional field                  │
└─────────────────────────────────┘

┌──────────────────┐
│ + Add Employee   │
│ [Submit Button]  │
└──────────────────┘
```

## Color & Styling System

### Color Palette
```
Primary (Text & Dark Elements):     #111827 (Dark Gray-Blue)
Secondary (Light Elements):         #ffffff (White)
Accent Color (Highlights):          #3b82f6 (Blue)
Border Color:                       #e5e7eb (Light Gray)
Background:                         #f5f7fa → #f8fbff (Soft Gradient)
Text Secondary:                     #6b7280 (Medium Gray)
Success:                            #16a34a (Green)
Danger:                             #dc2626 (Red)
Warning:                            #f59e0b (Orange)
Light Background:                   #f9fafb (Very Light)
```

### Typography
```
Heading (h1):       32px, Bold, Primary Color
Heading (h2):       20px, Bold, Primary Color
Heading (h3):       16px, Bold, Primary Color
Body Text:          14px, Regular, Secondary Gray
Label Text:         14px, Semi-bold, Medium Gray
Small Text:         12px, Regular, Light Gray
```

### Button States
```
Primary Button (Black):
- Normal:   Background: #111827, Color: White
- Hover:    Background: #0f172a, Color: White
- Active:   Scale: 0.98, Shadow: Increased

Secondary Button (Gray):
- Normal:   Background: #ffffff, Border: #d1d5db
- Hover:    Background: #f8fafc, Border: #d1d5db

Danger Button (Red):
- Normal:   Background: #fee2e2, Color: #dc2626
- Hover:    Background: #fecaca, Color: #b91c1c
```

### Input Field States
```
Default:
- Border:    #d1d5db (Light Gray)
- Background: White
- Color:     #111827 (Dark)

Focused:
- Border:    #3b82f6 (Blue)
- Background: White
- Shadow:    0 0 0 3px rgba(59, 130, 246, 0.1)

Filled:
- Border:    #d1d5db
- Value:     #111827
- Placeholder: #9ca3af (Light)
```

## Responsive Breakpoints

### Mobile (< 640px)
```
Single Column Layout:
- Management cards: 1 column, full width
- Form: Full width, adjusted padding
- Product grid: 2-3 columns (narrow cards)
- Buttons: Full width or side-by-side if 2
- Font sizes: Reduced by ~10%
```

### Tablet (640px - 1024px)
```
Two Column Layout:
- Dashboard: 2-column grid, medium spacing
- Products: 1 column (form full width, then list)
- Product grid: 3-4 columns
- Buttons: Standard sizing
- Spacing: Medium padding/margins
```

### Desktop (> 1024px)
```
Full Layout:
- Dashboard: 2-column grid with gap
- Products: Sticky sidebar (form) + main (list)
- Product grid: 4-5 columns
- Buttons: Standard sizing
- Spacing: Generous padding/margins
```

## Icon Usage

| Icon | Meaning | Context |
|------|---------|---------|
| 👥 | Employees | Navigation, section headers |
| 🧴 | Products/Perfume | Navigation, product cards |
| 🗑️ | Delete | Destructive action button |
| ← | Back | Navigation button |
| ✓ | Success | Status message |
| ✗ | Error | Status message |
| 📌 | Note/Info | Information alert |
| ➕ | Add/New | Action button |

## Layout Spacing

### Vertical Spacing (Margins)
```
Page Sections:   24px - 40px gap
Card Sections:   16px - 20px gap
Form Groups:     16px gap
List Items:      8px - 12px gap
Heading + Text:  12px gap
```

### Horizontal Spacing (Padding)
```
Page Padding:    20px - 40px (edges)
Card Padding:    28px (default), 20px (mobile)
Form Field Padding: 10px - 12px
Button Padding:  12px - 16px (horizontal)
               10px - 12px (vertical)
```

### Border Radius
```
Cards:              20px
Forms:              20px
Buttons:            8px
Input Fields:       8px
Icons/Badges:       16px
Product Cards:      12px
```

## Visual Hierarchy

### Page Structure
```
1. Header (Logo/Title, Actions)
2. Main Heading (Page title with icon)
3. Subheading (Descriptive text)
4. Primary Content (Forms/Lists)
5. Secondary Information (Alerts/Info boxes)
```

### Card Hierarchy
```
1. Image/Icon (Top, prominent)
2. Title (Bold, large text)
3. Subtitle/Category (Medium text, secondary color)
4. Price/Key Info (Bold, primary color)
5. Description (Regular text, tertiary color)
6. Action Buttons (Bottom)
```

### Form Hierarchy
```
1. Section Title (Bold, 20px)
2. Input Label (Semi-bold, 14px)
3. Input Field (Regular, 14px)
4. Helper Text (Light, 12px)
5. Submit Button (Center, prominent)
```

## Animation & Transitions

### Hover Effects
```
Cards:              translateY(-2px) + box-shadow
Management Cards:   translateY(-8px) + enhanced shadow
Buttons:            background-color change (0.3s)
Form Fields:        border-color change (0.3s)
```

### Transitions
```
Default Transition: all 0.3s ease
Quick Transition:   0.18s ease (cards)
Smooth Transition:  0.3s ease (buttons, inputs)
```

### Loading States
```
- Buttons: Disabled state with reduced opacity
- Form: Disabled inputs during submission
- Page: Loading message display
```

## Accessibility Features

- High contrast colors (#111827 on #ffffff)
- Clear focus states (blue border + shadow)
- Descriptive labels on all inputs
- Required field indicators (*)
- Error messages with color + icon
- Keyboard navigation support
- Semantic HTML structure
- ARIA labels where needed

---

**Version**: 1.0
**Last Updated**: April 2026
