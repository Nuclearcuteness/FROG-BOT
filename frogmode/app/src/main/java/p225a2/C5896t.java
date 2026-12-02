package p225a2;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p008B.AbstractC0203L;
import p199X1.AbstractC5617G;

/* renamed from: a2.t */
/* loaded from: classes3.dex */
public final class C5896t extends AbstractC5879c {

    /* renamed from: q */
    public RandomAccessFile f23217q;

    /* renamed from: r */
    public Uri f23218r;

    /* renamed from: s */
    public long f23219s;

    /* renamed from: t */
    public boolean f23220t;

    public C5896t() {
        super(false);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return this.f23218r;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        long j8 = this.f23219s;
        if (j8 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f23217q;
            String str = AbstractC5617G.f22445a;
            int read = randomAccessFile.read(bArr, i8, (int) Math.min(j8, i9));
            if (read > 0) {
                this.f23219s -= read;
                m9742a(read);
            }
            return read;
        } catch (IOException e3) {
            throw new C5895s(e3, 2000);
        }
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f23218r = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f23217q;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e3) {
                throw new C5895s(e3, 2000);
            }
        } finally {
            this.f23217q = null;
            if (this.f23220t) {
                this.f23220t = false;
                m9743b();
            }
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        Uri uri = c5889m.f23179a;
        long j8 = c5889m.f23184f;
        this.f23218r = uri;
        m9744c();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f23217q = randomAccessFile;
            try {
                randomAccessFile.seek(j8);
                long j9 = c5889m.f23185g;
                if (j9 == -1) {
                    j9 = this.f23217q.length() - j8;
                }
                this.f23219s = j9;
                if (j9 < 0) {
                    throw new C5895s(null, null, 2008);
                }
                this.f23220t = true;
                m9745d(c5889m);
                return this.f23219s;
            } catch (IOException e3) {
                throw new C5895s(e3, 2000);
            }
        } catch (FileNotFoundException e8) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new C5895s(e8, ((e8.getCause() instanceof ErrnoException) && ((ErrnoException) e8.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder m519t = AbstractC0203L.m519t("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            m519t.append(fragment);
            throw new C5895s(m519t.toString(), e8, 1004);
        } catch (SecurityException e9) {
            throw new C5895s(e9, 2006);
        } catch (RuntimeException e10) {
            throw new C5895s(e10, 2000);
        }
    }
}
