package p225a2;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* renamed from: a2.K */
/* loaded from: classes3.dex */
public final class C5876K extends AbstractC5879c {

    /* renamed from: q */
    public final int f23130q;

    /* renamed from: r */
    public final byte[] f23131r;

    /* renamed from: s */
    public final DatagramPacket f23132s;

    /* renamed from: t */
    public Uri f23133t;

    /* renamed from: u */
    public DatagramSocket f23134u;

    /* renamed from: v */
    public MulticastSocket f23135v;

    /* renamed from: w */
    public InetAddress f23136w;

    /* renamed from: x */
    public boolean f23137x;

    /* renamed from: y */
    public int f23138y;

    public C5876K(int i8) {
        super(true);
        this.f23130q = i8;
        byte[] bArr = new byte[2000];
        this.f23131r = bArr;
        this.f23132s = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return this.f23133t;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        int i10 = this.f23138y;
        DatagramPacket datagramPacket = this.f23132s;
        if (i10 == 0) {
            try {
                DatagramSocket datagramSocket = this.f23134u;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f23138y = length;
                m9742a(length);
            } catch (SocketTimeoutException e3) {
                throw new C5875J(e3, 2002);
            } catch (IOException e8) {
                throw new C5875J(e8, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i11 = this.f23138y;
        int min = Math.min(i11, i9);
        System.arraycopy(this.f23131r, length2 - i11, bArr, i8, min);
        this.f23138y -= min;
        return min;
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f23133t = null;
        MulticastSocket multicastSocket = this.f23135v;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f23136w;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f23135v = null;
        }
        DatagramSocket datagramSocket = this.f23134u;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f23134u = null;
        }
        this.f23136w = null;
        this.f23138y = 0;
        if (this.f23137x) {
            this.f23137x = false;
            m9743b();
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        Uri uri = c5889m.f23179a;
        this.f23133t = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f23133t.getPort();
        m9744c();
        try {
            this.f23136w = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f23136w, port);
            if (this.f23136w.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f23135v = multicastSocket;
                multicastSocket.joinGroup(this.f23136w);
                this.f23134u = this.f23135v;
            } else {
                this.f23134u = new DatagramSocket(inetSocketAddress);
            }
            this.f23134u.setSoTimeout(this.f23130q);
            this.f23137x = true;
            m9745d(c5889m);
            return -1L;
        } catch (IOException e3) {
            throw new C5875J(e3, 2001);
        } catch (SecurityException e8) {
            throw new C5875J(e8, 2006);
        }
    }
}
