# Employee Dashboard - Quick Start Guide

## Getting Started

### 1. Login to Your Account

```
URL: http://localhost:8080/SpringMvcHelloWorld/login

Username: user
Password: user123

Or create a new account by clicking "Sign up"
```

### 2. Main Dashboard

After logging in, you'll see the Employee Dashboard with two management options:

**👥 Employees**
- Add new employee records
- View employee information
- Manage employee details

**🧴 Products**
- Add new perfume products
- View all products in card format
- Delete products
- Manage product inventory

## Managing Products

### Adding a New Product

1. Click the **Products** card on the dashboard
2. Fill in the **Add New Product** form on the left:
   - **Product Name** - Name of the perfume (e.g., "Lavender Bliss")
   - **Title / Tagline** - Short description (e.g., "Fresh & Calming")
   - **Price** - Price in Rupees (e.g., 1500)
   - **Product Image URL** - Link to product image (optional)
   - **Notes / Description** - Detailed product info (optional)
3. Click **+ Add Product** button
4. Product appears in the product list on the right

### Viewing Products

- All products are displayed as cards on the right side
- Each card shows:
  - Product image (or default icon if no image)
  - Product name
  - Tagline/category
  - Price
  - Description (truncated)

### Deleting a Product

1. Find the product in the list
2. Click the **🗑️ Delete** button
3. Confirm deletion when prompted
4. Product is removed from the list

### Product Image URL Tips

- Use image URLs from public sources
- Recommended image dimensions: Square (e.g., 400x400px)
- Supported formats: JPG, PNG, GIF
- If image fails to load, default icon (🧴) is shown

### Example Product

```
Product Name: Midnight Rose
Tagline: Elegant Evening Fragrance
Price: 2500
Image: https://via.placeholder.com/400x400?text=Midnight+Rose
Description: A sophisticated blend of rose, amber, and musk. 
             Perfect for evening events. Top notes: Rose, Bergamot.
             Middle notes: Jasmine, Iris. Base notes: Sandalwood, Musk.
```

## Managing Employees

### Adding a New Employee

1. Click the **Employees** card on the dashboard
2. Fill in the **Add New Employee** form:
   - **Full Name** - Employee's complete name
   - **Email Address** - Valid email address
   - **Contact Number** - Phone number
   - **Position** - Select from dropdown:
     - Manager
     - Sales Executive
     - Product Specialist
     - Customer Support
     - Inventory Manager
     - Marketing Executive
     - Other
   - **Age** - Optional
   - **Address** - Optional
3. Click **+ Add Employee** button
4. Employee record is created

### Employee Positions Explained

| Position | Responsibility |
|----------|-----------------|
| Manager | Overall team management and oversight |
| Sales Executive | Product sales and customer relations |
| Product Specialist | Product knowledge and customer support |
| Customer Support | Customer service and inquiries |
| Inventory Manager | Stock management and tracking |
| Marketing Executive | Marketing campaigns and promotions |
| Other | Custom position |

### Viewing Employees

- Current logged-in employee info is displayed
- Employee records are stored in the database
- Complete employee list view coming soon

### Example Employee

```
Full Name: Priya Sharma
Email: priya.sharma@company.com
Contact: +91-9876543210
Position: Product Specialist
Age: 28
Address: Mumbai, Maharashtra, India
```

## Dashboard Features

### Main Dashboard

The main dashboard serves as the central hub with:
- Welcome message with your username
- Two management cards (Employees & Products)
- Easy navigation with hover effects
- Logout button in top right

### Responsive Design

The dashboard works on all devices:
- **Desktop** - Full layout with side-by-side forms and lists
- **Tablet** - Stacked layout with comfortable spacing
- **Mobile** - Single column layout optimized for touch

### Logout

Click the **Logout** button (top right corner) to:
- End your session
- Clear all session data
- Redirect to login page

## Tips & Tricks

### 1. Keyboard Shortcuts
- Press `Enter` in any form field to navigate to next field
- Press `Tab` to move between form fields

### 2. Form Validation
- Red error messages indicate required fields
- Fill all fields marked with * (asterisk)
- Email addresses are validated automatically

### 3. Image URLs
- Paste direct image URLs from:
  - Google Images (right-click → Copy image link)
  - Image hosting sites (Imgur, CloudImagery, etc.)
  - Your own server
- Test URLs before saving

### 4. Bulk Operations
- Products are added one at a time
- Delete multiple products by repeating the delete process
- Consider importing CSV for bulk operations (future feature)

### 5. Data Backup
- All data is stored in the database
- Regular backups are recommended
- Export product list periodically for safety

## Common Tasks

### Task 1: Add 5 Products
```
1. Login to dashboard
2. Click Products card
3. Fill and submit form 5 times with different products
4. See all 5 products in the list
```

### Task 2: Organize Employees by Team
```
1. Go to Employees section
2. Create multiple employee records
3. Assign different positions to each
4. Group by position in your team structure
```

### Task 3: Update Product Information
```
1. Delete old product record
2. Add new product with updated info
3. Note: Direct editing coming soon
```

## Troubleshooting

### Q: I forgot my password
**A:** Create a new account with different username or contact admin

### Q: Product image not showing
**A:** Check image URL is correct and publicly accessible

### Q: Can't add employee
**A:** Ensure all required fields are filled (marked with *)

### Q: Got disconnected/logged out
**A:** Your session may have expired. Log in again.

### Q: Changes not saved
**A:** Check for error messages and ensure internet connection is active

### Q: Form fields not clearing after submission
**A:** Refresh page to see updated list

### Q: Slow performance
**A:** Database may be processing. Wait a moment and try again.

## Keyboard Navigation

| Key | Action |
|-----|--------|
| Tab | Move to next form field |
| Shift+Tab | Move to previous form field |
| Enter | Submit form (when in form) |
| Ctrl+A | Select all text in field |
| Escape | Close any confirmation dialogs |

## Browser Tips

### Best Experience
- Use latest Chrome, Firefox, or Safari
- Enable JavaScript in browser settings
- Allow cookies for session management
- Disable ad blockers (may interfere with loading)

### If Page Looks Wrong
1. Press `Ctrl+Shift+Del` to clear cache
2. Press `Ctrl+Shift+R` for hard refresh
3. Try different browser if issue persists

## Data Examples

### Sample Products to Add

1. **Rose Paradise**
   - Tagline: Sweet & Romantic
   - Price: 1800
   - Description: Beautiful rose perfume for romantic occasions

2. **Ocean Breeze**
   - Tagline: Fresh & Invigorating
   - Price: 1500
   - Description: Refreshing cologne with citrus notes

3. **Amber Dreams**
   - Tagline: Warm & Exotic
   - Price: 2200
   - Description: Luxurious amber perfume for special events

### Sample Employees to Add

1. Rajesh Kumar - Manager
2. Anjali Singh - Product Specialist
3. Vikram Patel - Sales Executive
4. Deepa Sharma - Customer Support

## Legal & Security

- Keep passwords confidential
- Don't share login credentials
- Report suspicious activity to admin
- Data is encrypted and secure
- Regular security updates are applied

## Support & Help

- Check application logs for errors
- Refer to EMPLOYEE_DASHBOARD_GUIDE.md for detailed documentation
- Contact system administrator for issues
- Check browser console (F12) for technical errors

## Next Steps

1. ✅ Login to dashboard
2. ✅ Add a few sample products
3. ✅ Add some team members
4. ✅ Explore all features
5. ✅ Set up your team structure
6. ✅ Start managing your products

---

**Version**: 1.0
**Last Updated**: April 2026
**Questions?** Check EMPLOYEE_DASHBOARD_GUIDE.md for comprehensive documentation
