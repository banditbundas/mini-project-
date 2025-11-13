# Quick Setup Guide

## Prerequisites Check

Before starting, ensure you have:
- ✅ Java JDK 11 or higher installed
- ✅ MySQL 8.0 or higher installed and running
- ✅ Maven 3.6+ installed

## Step-by-Step Setup

### 1. Database Setup

#### Option A: Automatic (Recommended)
The application will automatically create the database if it doesn't exist (when `createDatabaseIfNotExist=true` is set in the connection URL).

#### Option B: Manual Setup
```sql
-- Connect to MySQL
mysql -u root -p

-- Create database
CREATE DATABASE student_management;

-- Or run the schema script
SOURCE database/schema.sql;
```

### 2. Configure Database Connection

Edit `src/main/resources/application.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/student_management?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
db.username=your_mysql_username
db.password=your_mysql_password
```

### 3. Build the Project

```bash
# Navigate to project directory
cd Online-student-management

# Clean and build
mvn clean install
```

### 4. Run the Application

#### Option A: Using Maven
```bash
mvn exec:java -Dexec.mainClass="com.studentmanagement.MainApp"
```

#### Option B: Using IDE
1. Open the project in IntelliJ IDEA or Eclipse
2. Navigate to `src/main/java/com/studentmanagement/MainApp.java`
3. Right-click and select "Run MainApp"

#### Option C: Using Java Command
```bash
# First, compile
mvn compile

# Then run
java -cp "target/classes:target/dependency/*" com.studentmanagement.MainApp
```

## Troubleshooting

### Issue: "Connection refused" or "Access denied"
- **Solution**: Check MySQL is running and credentials are correct
- Verify MySQL service: `mysql -u root -p`

### Issue: "ClassNotFoundException"
- **Solution**: Run `mvn clean install` to download dependencies
- Check Maven is properly configured: `mvn --version`

### Issue: "Table doesn't exist"
- **Solution**: Hibernate will auto-create tables on first run
- Or manually run `database/schema.sql`

### Issue: "Port already in use"
- **Solution**: Change MySQL port in `application.properties` or stop conflicting service

## Testing the Application

1. **Start the application** - You should see the main menu
2. **View sample data** - The app initializes with sample students and courses
3. **Try operations**:
   - View all students (Option 3)
   - View all courses (Option 4)
   - Process a payment (Option 9)
   - View payments (Option 11)

## Database Verification

After running the application, verify tables were created:

```sql
USE student_management;
SHOW TABLES;
SELECT * FROM students;
SELECT * FROM courses;
SELECT * FROM payments;
```

## Next Steps

- Explore the code structure
- Try different CRUD operations
- Test transaction rollback by causing errors
- Modify the code to add new features

