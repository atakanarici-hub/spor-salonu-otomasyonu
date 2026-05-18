# 🏋️‍♂️ Spor Salonu Otomasyon Sistemi (Java & SQLite)

Bu proje, bir spor salonunun üye kayıt, güncelleme, silme ve listeleme (CRUD) operasyonlarını yönetmek amacıyla geliştirilmiş bir masaüstü uygulamasıdır. 

## 🚀 Kullanılan Teknolojiler ve Mimari
* **Dil:** Java (JDK 17)
* **Arayüz (GUI):** Java Swing
* **Tema:** FlatLaf (Modern Dark Mode Arayüzü)
* **Veritabanı:** SQLite (Gömülü, kurulum gerektirmez)
* **Bağımlılık Yönetimi:** Maven

## 💡 Temel Özellikler
1. **Güvenli Giriş Sistemi:** Hardcoded olmayan, veritabanı bağlantısı ile tetiklenen başlangıç ekranı.
2. **Tam CRUD Operasyonları:** Üye Ekleme, Silme, Güncelleme ve Listeleme.
3. **Anlık Arama (In-Memory Search):** Tablo üzerinde `TableRowSorter` kullanılarak gecikmesiz (real-time) filtreleme.
4. **Dinamik İstatistik Paneli:** Toplam üye, aylık ve yıllık üye dağılımlarını anlık gösteren Dashboard.
5. **Otomatik Veritabanı Kurulumu:** Uygulama ilk kez çalıştırıldığında gerekli `.db` dosyasını ve tabloları otomatik oluşturur.

## 🛠️ Nasıl Çalıştırılır?
Projeyi klonladıktan sonra IDE (NetBeans, IntelliJ vb.) üzerinden Maven bağımlılıklarını yükleyin (Clean and Build) ve `GorselProgramlama.java` ana sınıfını çalıştırın. Harici bir SQL sunucusu (XAMPP vb.) kurmanıza gerek yoktur.

---
