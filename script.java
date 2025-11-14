document.addEventListener('DOMContentLoaded', () => {
    const container = document.getElementById('heart-container');
    const textToRepeat = 'wiwiw'; // Diubah dari 'nombre'
    const numPoints = 120; // Jumlah teks yang akan ditempatkan di sekeliling hati
    const scaleFactor = 250; // Skala untuk menyesuaikan ukuran hati
    
    // Fungsi matematika untuk koordinat bentuk hati (Cardioid)
    function heartFunction(t) {
        // t adalah sudut dalam radian
        const x = scaleFactor * (16 * Math.sin(t) ** 3);
        const y = -scaleFactor * (13 * Math.cos(t) - 5 * Math.cos(2 * t) - 2 * Math.cos(3 * t) - Math.cos(4 * t));
        return { x, y };
    }

    // Menghasilkan dan menempatkan teks
    for (let i = 0; i < numPoints; i++) {
        const t = (i / numPoints) * (2 * Math.PI); // Sudut dari 0 sampai 2*PI
        const { x, y } = heartFunction(t);

        const textElement = document.createElement('div');
        textElement.className = 'heart-text';
        textElement.textContent = textToRepeat; // Menggunakan 'wiwiw'
        
        // Penempatan di sekitar titik tengah container (300px, 300px)
        textElement.style.left = `${300 + x}px`;
        textElement.style.top = `${300 + y}px`;
        
        // Sedikit rotasi acak untuk kesan visual yang lebih dinamis
        const rotation = Math.random() * 40 - 20; 
        textElement.style.transform = `translate(-50%, -50%) rotate(${rotation}deg)`;

        container.appendChild(textElement);
    }

    // Menambahkan teks besar di tengah
    const centerText = document.createElement('div');
    centerText.id = 'center-text';
    centerText.textContent = textToRepeat; // Menggunakan 'wiwiw'
    container.appendChild(centerText);
});