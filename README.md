# Các câu lệnh để khởi chạy máy ảo

1. Xem danh sách các máy ảo có trên thiết bị thông qua emulator:
   ``` java
   emulator -list-avds
   ```
2. Khởi chạy máy ảo bằng emulator:
   ``` java
   //Thay Pixel_6_API_35 bằng tên thiết bị của bạn
   emulator -avd Pixel_6_API_35 
   ```

# Các câu lệnh cmd với adb:

1. Lấy danh sách tên của thiết bị đang kết nối:
   ``` java
   //Bước 1: Truy cập vào nơi chứa file adb.exe. Thông thường nó nằm trong mục platform-tools của ANDROID_HOME. 
   //Tại thư mục này mở màn hình cmd lên.
   //Bước 2: Nhập lệnh sau vào màn cmd
   adb devices
   ```
2. Lấy appPackage và appActivity của màn hình hiện tại:
   ``` java
   //Bước 1: Truy cập vào nơi chứa file adb.exe. Thông thường nó nằm trong mục platform-tools của ANDROID_HOME. 
   //Tại thư mục này mở màn hình cmd lên.
   //Bước 2: Nhập lệnh sau vào màn cmd
   adb shell
   //Bước 3: Nhập tiếp lệnh sau vào màn hình cmd hiện tại.
   dumpsys window displays | grep -E 'mCurrentFocus'
   ```

# Các câu lệnh cmd thực thi test case

## Thực thi các test case với máy ảo

1. Run test case:
    ``` java
   //LƯU Ý LỆNH NÀY SẼ CHẠY TOÀN BỘ TEST CASE VỚI MÔI TRƯỜNG LÀ AOS_Virtual.
   //Do đó có thể dẫn đến việc nó gây ra lỗi cho chạy cả những test case của PhysicalDevices
    mvn verify test -Denvironment=AOS_Virtual
   ```
2. Run test case với tag name:
   ``` java
   //Lệnh này chỉ chạy những test case có tagname = @VirtualDevice (Thay bằng tagname khác nếu muốn)
    mvn verify test -Denvironment=AOS_Virtual -D"cucumber.filter.tags=@VirtualDevice"
   ```
3. Run test case với nhiều tag name:
    ``` java
   // Các lệnh này cho phép thực hiện với các testcase có thể có nhiều tagname
   // Hiện tại trong demo này chỉ có 1 testcase có tagname phục vụ cho máy ảo. Tôi sẽ update sau
   // Thực thi các testcase có ít nhât 1 trong hai tagname
   mvn verify test -Denvironment=AOS_Virtual -D"cucumber.filter.tags=@tagname1 or @tagname2" 
   // Thực thi các testcae có cả hai tag name
   mvn verify test -Denvironment=AOS_Virtual -D"cucumber.filter.tags=@tagname1 and @tagname2"
   ```

## Thực thi các test case với máy thật

1. Run test case:
    ``` java
   //LƯU Ý LỆNH NÀY SẼ CHẠY TOÀN BỘ TEST CASE VỚI MÔI TRƯỜNG LÀ AOS_Physical.
   //Do đó có thể dẫn đến việc nó gây ra lỗi cho chạy cả những test case của VirtualDevices
    mvn verify test -Denvironment=AOS_Physical
   ```
2. Run test case với tag name:
   ``` java
   //Lệnh này chỉ chạy những test case có tagname = @TestCodeExamples (Thay bằng tagname khác nếu muốn)
    mvn verify test -Denvironment=AOS_Physical -D"cucumber.filter.tags=@TestCodeExamples"
   ```
3. Run test case với nhiều tag name:
    ``` java
   //Lệnh này cho phép thực hiện với các testcase có thể có nhiều tagname
   // Thực thi các testcase có ít nhât 1 trong hai tagname
   mvn verify test -Denvironment=AOS_Virtual -D"cucumber.filter.tags=@TestCodeExamples or @TestSearchInApp"
   // Thực thi các testcae có cả hai tag name
   mvn verify test -Denvironment=AOS_Virtual -D"cucumber.filter.tags=@TestCodeExamples or @TestSearchInApp" 
   ```