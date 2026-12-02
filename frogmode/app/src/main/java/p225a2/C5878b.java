package p225a2;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p199X1.AbstractC5617G;

/* renamed from: a2.b */
/* loaded from: classes3.dex */
public final class C5878b extends AbstractC5879c {

    /* renamed from: q */
    public final AssetManager f23139q;

    /* renamed from: r */
    public Uri f23140r;

    /* renamed from: s */
    public InputStream f23141s;

    /* renamed from: t */
    public long f23142t;

    /* renamed from: u */
    public boolean f23143u;

    public C5878b(Context context) {
        super(false);
        this.f23139q = context.getAssets();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return this.f23140r;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        long j8 = this.f23142t;
        if (j8 != 0) {
            if (j8 != -1) {
                try {
                    i9 = (int) Math.min(j8, i9);
                } catch (IOException e3) {
                    throw new C5877a(e3, 2000);
                }
            }
            InputStream inputStream = this.f23141s;
            String str = AbstractC5617G.f22445a;
            int read = inputStream.read(bArr, i8, i9);
            if (read != -1) {
                long j9 = this.f23142t;
                if (j9 != -1) {
                    this.f23142t = j9 - read;
                }
                m9742a(read);
                return read;
            }
        }
        return -1;
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f23140r = null;
        try {
            try {
                InputStream inputStream = this.f23141s;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e3) {
                throw new C5877a(e3, 2000);
            }
        } finally {
            this.f23141s = null;
            if (this.f23143u) {
                this.f23143u = false;
                m9743b();
            }
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        try {
            Uri uri = c5889m.f23179a;
            long j8 = c5889m.f23184f;
            this.f23140r = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            m9744c();
            InputStream open = this.f23139q.open(path, 1);
            this.f23141s = open;
            if (open.skip(j8) < j8) {
                throw new C5877a(null, 2008);
            }
            long j9 = c5889m.f23185g;
            if (j9 != -1) {
                this.f23142t = j9;
            } else {
                long available = this.f23141s.available();
                this.f23142t = available;
                if (available == 2147483647L) {
                    this.f23142t = -1L;
                }
            }
            this.f23143u = true;
            m9745d(c5889m);
            return this.f23142t;
        } catch (C5877a e3) {
            throw e3;
        } catch (IOException e8) {
            throw new C5877a(e8, e8 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }
}
