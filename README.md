# react-native-pixlog

Helper SDK untuk integrasi **brownfield React Native** di Android yang memisahkan *contract* (React Native) dari implementasi (*native Android*).

## Gambaran Besar

`react-native-pixlog` berfungsi sebagai penghubung (*bridge/contract*) agar aplikasi Android host dapat mengontrol dan mengubah **business logic** maupun **tampilan (UI)** yang dipanggil dari sisi React Native melalui pola **delegate**.

### Keunggulan

- **Tanpa perlu update SDK berulang kali**: Cukup pasang SDK ini satu kali sebagai kontrak dasar.
- **Fleksibel di sisi native**: Perubahan alur bisnis maupun penyesuaian komponen UI cukup di-*override* langsung melalui delegate di project Android host tanpa memodifikasi isi SDK.

## Cara Kerja Singkat

1. **Sisi React Native** memanggil kontrak SDK (`SDK` / komponen native) seperti biasa.
2. **Sisi Android Host** mendaftarkan `RNPixlogSDKPackage` dan meng-*override* implementasi melalui `RNPixlogSDKDelegate` (untuk business logic / navigasi) serta `CoilImageDelegate` (untuk tampilan UI) lewat `RNPixlogSDKManager.getInstance()`.

## Lisensi

MIT © Richard
