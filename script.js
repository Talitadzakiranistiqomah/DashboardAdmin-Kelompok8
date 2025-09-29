<script>
    // Pastikan variabel data sudah ada
    let anggaranData = [ /* ... data ... */ ];

    // FUNGSI READ
    function renderTable() { /* ... */ } 

    // FUNGSI DELETE (Dipanggil tombol Hapus)
    function hapusAnggaran(id) { 
        if (confirm(`Anda yakin ingin menghapus Anggaran ID A00${id}?`)) {
            // Logika Hapus
            anggaranData = anggaranData.filter(item => item.id !== id);
            renderTable(); 
            alert(`Anggaran ID A00${id} berhasil dihapus.`);
        }
    }

    // FUNGSI UPDATE/RENAME (Dipanggil tombol Edit)
    function tampilkanModal(id) {
        // Logika mengisi form dan menampilkan modal
        document.getElementById('editModal').style.display = 'block';
    }

    // FUNGSI UNTUK MENYIMPAN HASIL EDIT
    function simpanPerubahan() { /* ... */ } 
    
    // FUNGSI TAMBAH
    function tambahAnggaran() { /* ... */ }

    // Memastikan tabel dimuat saat halaman dibuka
    document.addEventListener('DOMContentLoaded', renderTable);
</script>