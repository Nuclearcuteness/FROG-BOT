package p021C3;

import android.content.res.AssetManager;
import android.os.Build;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.concurrent.Executor;
import p410v2.C11460e;

/* renamed from: C3.c */
/* loaded from: classes3.dex */
public final class C0451c {

    /* renamed from: a */
    public final AssetManager f1578a;

    /* renamed from: b */
    public final Executor f1579b;

    /* renamed from: c */
    public final InterfaceC0452d f1580c;

    /* renamed from: d */
    public final byte[] f1581d;

    /* renamed from: e */
    public final File f1582e;

    /* renamed from: f */
    public final String f1583f;

    /* renamed from: g */
    public boolean f1584g = false;

    /* renamed from: h */
    public C11460e[] f1585h;

    /* renamed from: i */
    public byte[] f1586i;

    public C0451c(AssetManager assetManager, Executor executor, InterfaceC0452d interfaceC0452d, String str, File file) {
        this.f1578a = assetManager;
        this.f1579b = executor;
        this.f1580c = interfaceC0452d;
        this.f1583f = str;
        this.f1582e = file;
        int i8 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i8 >= 24) {
            if (i8 < 31) {
                switch (i8) {
                    case 24:
                    case 25:
                        bArr = AbstractC0456h.f1598g;
                        break;
                    case 26:
                        bArr = AbstractC0456h.f1597f;
                        break;
                    case 27:
                        bArr = AbstractC0456h.f1596e;
                        break;
                    case 28:
                    case 29:
                    case 30:
                        bArr = AbstractC0456h.f1595d;
                        break;
                }
            } else {
                bArr = AbstractC0456h.f1594c;
            }
        }
        this.f1581d = bArr;
    }

    /* renamed from: a */
    public final boolean m1128a() {
        if (this.f1581d == null) {
            m1131d(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        File file = this.f1582e;
        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    m1131d(4, null);
                    return false;
                }
            } catch (IOException unused) {
                m1131d(4, null);
                return false;
            }
        } else if (!file.canWrite()) {
            m1131d(4, null);
            return false;
        }
        this.f1584g = true;
        return true;
    }

    /* renamed from: b */
    public final FileInputStream m1129b(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e3) {
            String message = e3.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.f1580c.mo35i();
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:5|(2:6|7)|8|9|(3:49|50|(4:52|53|54|55)(2:59|60))|11|(4:20|21|(3:28|29|(3:31|32|33)(2:34|35))(1:(1:24))|(1:26))) */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x005d, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x005e, code lost:
    
        r1.mo34e(7, r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0451c m1130c() {
        FileInputStream fileInputStream;
        C11460e[] c11460eArr;
        C11460e[] c11460eArr2;
        int i8;
        FileInputStream m1129b;
        AssetManager assetManager = this.f1578a;
        InterfaceC0452d interfaceC0452d = this.f1580c;
        if (!this.f1584g) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
        byte[] bArr = this.f1581d;
        if (bArr != null) {
            C0451c c0451c = null;
            try {
                try {
                    fileInputStream = m1129b(assetManager, "dexopt/baseline.prof");
                } catch (FileNotFoundException e3) {
                    interfaceC0452d.mo34e(6, e3);
                    fileInputStream = null;
                    if (fileInputStream != null) {
                    }
                    c11460eArr2 = this.f1585h;
                    if (c11460eArr2 != null) {
                    }
                    return this;
                } catch (IOException e8) {
                    interfaceC0452d.mo34e(7, e8);
                    fileInputStream = null;
                    if (fileInputStream != null) {
                    }
                    c11460eArr2 = this.f1585h;
                    if (c11460eArr2 != null) {
                    }
                    return this;
                }
                if (fileInputStream != null) {
                    try {
                        try {
                        } catch (IOException e9) {
                            interfaceC0452d.mo34e(7, e9);
                            fileInputStream.close();
                            c11460eArr = null;
                            this.f1585h = c11460eArr;
                            c11460eArr2 = this.f1585h;
                            if (c11460eArr2 != null) {
                                try {
                                    m1129b = m1129b(assetManager, "dexopt/baseline.profm");
                                    if (m1129b == null) {
                                    }
                                } catch (FileNotFoundException e10) {
                                    interfaceC0452d.mo34e(9, e10);
                                } catch (IOException e11) {
                                    interfaceC0452d.mo34e(7, e11);
                                } catch (IllegalStateException e12) {
                                    this.f1585h = null;
                                    interfaceC0452d.mo34e(8, e12);
                                }
                                if (c0451c == null) {
                                }
                            }
                            return this;
                        }
                    } catch (IllegalStateException e13) {
                        interfaceC0452d.mo34e(8, e13);
                        fileInputStream.close();
                        c11460eArr = null;
                        this.f1585h = c11460eArr;
                        c11460eArr2 = this.f1585h;
                        if (c11460eArr2 != null) {
                        }
                        return this;
                    }
                    if (!Arrays.equals(AbstractC0456h.f1592a, AbstractC0456h.m1141f(fileInputStream, 4))) {
                        throw new IllegalStateException("Invalid magic");
                    }
                    c11460eArr = AbstractC0456h.m1147l(fileInputStream, AbstractC0456h.m1141f(fileInputStream, 4), this.f1583f);
                    this.f1585h = c11460eArr;
                }
                c11460eArr2 = this.f1585h;
                if (c11460eArr2 != null && (i8 = Build.VERSION.SDK_INT) >= 24 && (i8 >= 31 || i8 == 24 || i8 == 25)) {
                    m1129b = m1129b(assetManager, "dexopt/baseline.profm");
                    if (m1129b == null) {
                        try {
                            if (!Arrays.equals(AbstractC0456h.f1593b, AbstractC0456h.m1141f(m1129b, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            this.f1585h = AbstractC0456h.m1144i(m1129b, AbstractC0456h.m1141f(m1129b, 4), bArr, c11460eArr2);
                            m1129b.close();
                            c0451c = this;
                        } catch (Throwable th) {
                            try {
                                m1129b.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } else if (m1129b != null) {
                        m1129b.close();
                    }
                    if (c0451c == null) {
                        return c0451c;
                    }
                }
            } finally {
                try {
                    fileInputStream.close();
                } catch (IOException e14) {
                    interfaceC0452d.mo34e(7, e14);
                }
            }
        }
        return this;
    }

    /* renamed from: d */
    public final void m1131d(int i8, Serializable serializable) {
        this.f1579b.execute(new RunnableC0450b(this, i8, serializable, 0));
    }

    /* renamed from: e */
    public final void m1132e() {
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream;
        InterfaceC0452d interfaceC0452d = this.f1580c;
        C11460e[] c11460eArr = this.f1585h;
        if (c11460eArr == null || (bArr = this.f1581d) == null) {
            return;
        }
        if (!this.f1584g) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(AbstractC0456h.f1592a);
                byteArrayOutputStream.write(bArr);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e3) {
            interfaceC0452d.mo34e(7, e3);
        } catch (IllegalStateException e8) {
            interfaceC0452d.mo34e(8, e8);
        }
        if (AbstractC0456h.m1150o(byteArrayOutputStream, bArr, c11460eArr)) {
            this.f1586i = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f1585h = null;
        } else {
            interfaceC0452d.mo34e(5, null);
            this.f1585h = null;
            byteArrayOutputStream.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final boolean m1133f() {
        byte[] bArr = this.f1586i;
        if (bArr != null) {
            if (!this.f1584g) {
                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            }
            try {
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(this.f1582e);
                        try {
                            FileChannel channel = fileOutputStream.getChannel();
                            try {
                                FileLock tryLock = channel.tryLock();
                                if (tryLock != null) {
                                    try {
                                        if (tryLock.isValid()) {
                                            byte[] bArr2 = new byte[Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN];
                                            while (true) {
                                                int read = byteArrayInputStream.read(bArr2);
                                                if (read <= 0) {
                                                    m1131d(1, null);
                                                    tryLock.close();
                                                    channel.close();
                                                    fileOutputStream.close();
                                                    byteArrayInputStream.close();
                                                    return true;
                                                }
                                                fileOutputStream.write(bArr2, 0, read);
                                            }
                                        }
                                    } finally {
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e3) {
                    m1131d(6, e3);
                    return false;
                } catch (IOException e8) {
                    m1131d(7, e8);
                    return false;
                }
            } finally {
                this.f1586i = null;
                this.f1585h = null;
            }
        }
        return false;
    }
}
