package p320k5;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0916o;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6438j;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: k5.A0 */
/* loaded from: classes3.dex */
public final class C8995A0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f37662q;

    /* renamed from: r */
    public final /* synthetic */ File f37663r;

    /* renamed from: s */
    public final /* synthetic */ C9384q0 f37664s;

    /* renamed from: t */
    public final /* synthetic */ Context f37665t;

    /* renamed from: u */
    public final /* synthetic */ C9013C0 f37666u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8995A0(InterfaceC2717d interfaceC2717d, Context context, File file, C9384q0 c9384q0, C9013C0 c9013c0) {
        super(2, interfaceC2717d);
        this.f37663r = file;
        this.f37664s = c9384q0;
        this.f37665t = context;
        this.f37666u = c9013c0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8995A0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8995A0 c8995a0 = new C8995A0(interfaceC2717d, this.f37665t, this.f37663r, this.f37664s, this.f37666u);
        c8995a0.f37662q = obj;
        return c8995a0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x011c, code lost:
    
        r11 = (p322k7.C9528m0) r4.f37735o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0125, code lost:
    
        r18 = r7;
        r12 = r6;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x023f  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        File file;
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        InputStream inputStream;
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        byte[] bArr;
        long j8;
        C9528m0 c9528m0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        File file2 = this.f37663r;
        boolean isFile = file2.isFile();
        C9384q0 c9384q0 = this.f37664s;
        if (isFile) {
            try {
                m7903z = AbstractC9022D0.m15129a(file2);
            } catch (Throwable th2) {
                m7903z = AbstractC4759u.m7903z(th2);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            String str = (String) m7903z;
            if (str != null && str.equalsIgnoreCase(c9384q0.f39609d)) {
                file = file2;
                if (file != null) {
                    C12470D c12470d = (C12470D) AbstractC9022D0.f37761a.getValue();
                    AbstractC5444k.m9028h(c9384q0, "release");
                    AbstractC5444k.m9028h(c12470d, "client");
                    File parentFile = file2.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    File file3 = new File(file2.getParentFile(), AbstractC5147m.m8442m(file2.getName(), ".part"));
                    file3.delete();
                    C12472F c12472f = new C12472F();
                    c12472f.m19719i(c9384q0.f39608c);
                    c12472f.m19715e("Accept", "application/vnd.android.package-archive");
                    c12472f.m19715e("Cache-Control", "no-cache");
                    c12472f.m19715e("User-Agent", "FrogMode/1.0.30");
                    try {
                        C12476J m2010f = c12470d.m19710b(c12472f.m19712b()).m2010f();
                        try {
                            if (!m2010f.m19739e()) {
                                throw new IllegalStateException(("The update download is unavailable (" + m2010f.f52603p + ").").toString());
                            }
                            AbstractC12477K abstractC12477K = m2010f.f52606s;
                            if (abstractC12477K == null) {
                                throw new IllegalStateException("The update download was empty.");
                            }
                            long mo2382e = abstractC12477K.mo2382e();
                            Long valueOf = mo2382e >= 0 ? Long.valueOf(mo2382e) : null;
                            if (valueOf != null && !new C6438j(1L, 536870912L).m11051j(valueOf.longValue())) {
                                throw new IllegalArgumentException("The update file has an invalid size.");
                            }
                            InputStream m19742b = abstractC12477K.m19742b();
                            try {
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file3), 8192);
                                try {
                                    try {
                                        bArr = new byte[65536];
                                        j8 = 0;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        Throwable th4 = th;
                                        try {
                                            throw th4;
                                        } catch (Throwable th5) {
                                            AbstractC3488b.m6408s(inputStream, th4);
                                            throw th5;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    inputStream = m19742b;
                                    bufferedOutputStream = bufferedOutputStream2;
                                }
                                while (true) {
                                    long j9 = j8;
                                    while (true) {
                                        int read = m19742b.read(bArr);
                                        C9013C0 c9013c0 = this.f37666u;
                                        if (read >= 0) {
                                            j8 += read;
                                            if (j8 > 536870912) {
                                                inputStream = m19742b;
                                                bufferedOutputStream = bufferedOutputStream2;
                                                throw new IllegalArgumentException("The update file is too large.");
                                            }
                                            bufferedOutputStream2.write(bArr, 0, read);
                                            if (j8 - j9 >= 262144) {
                                                break;
                                            }
                                            if (valueOf != null) {
                                                try {
                                                    if (j8 == valueOf.longValue()) {
                                                        break;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    inputStream = m19742b;
                                                    bufferedOutputStream = bufferedOutputStream2;
                                                }
                                            }
                                            th = th;
                                            th = th;
                                            try {
                                                throw th;
                                            } catch (Throwable th8) {
                                                AbstractC3488b.m6408s(bufferedOutputStream, th);
                                                throw th8;
                                            }
                                        }
                                        InputStream inputStream2 = m19742b;
                                        bufferedOutputStream2.close();
                                        inputStream2.close();
                                        if (j8 <= 0 || !(valueOf == null || j8 == valueOf.longValue())) {
                                            throw new IllegalArgumentException("The update download was incomplete.");
                                        }
                                        Long valueOf2 = Long.valueOf(valueOf != null ? valueOf.longValue() : j8);
                                        C9528m0 c9528m02 = (C9528m0) c9013c0.f37735o;
                                        C9456y0 c9456y0 = new C9456y0(EnumC9447x0.f39900n, c9384q0, j8, valueOf2, null, 16);
                                        c9528m02.getClass();
                                        c9528m02.m15773k(null, c9456y0);
                                        m2010f.close();
                                        if (!AbstractC7056w.m12384B0(AbstractC9022D0.m15129a(file3), c9384q0.f39609d, true)) {
                                            throw new IllegalArgumentException("The update checksum did not match.");
                                        }
                                        file2.delete();
                                        if (!file3.renameTo(file2)) {
                                            AbstractC4000l.m7144u0(file3, file2);
                                            file3.delete();
                                        }
                                    }
                                    C9456y0 c9456y02 = new C9456y0(EnumC9447x0.f39900n, c9384q0, j8, valueOf, null, 16);
                                    c9528m0.getClass();
                                    c9528m0.m15773k(null, c9456y02);
                                    j8 = j8;
                                    m19742b = inputStream;
                                    bufferedOutputStream2 = bufferedOutputStream;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                inputStream = m19742b;
                            }
                        } catch (Throwable th10) {
                            try {
                                throw th10;
                            } catch (Throwable th11) {
                                AbstractC3488b.m6408s(m2010f, th10);
                                throw th11;
                            }
                        }
                    } catch (Throwable th12) {
                        file3.delete();
                        if (th12 instanceof CancellationException) {
                            throw th12;
                        }
                        throw th12;
                    }
                } else {
                    file2 = file;
                }
                Context context = this.f37665t;
                AbstractC5444k.m9025e(context);
                C0916o c0916o = AbstractC9022D0.f37761a;
                AbstractC5444k.m9028h(c9384q0, "release");
                PackageManager packageManager = context.getPackageManager();
                AbstractC5444k.m9025e(packageManager);
                String absolutePath = file2.getAbsolutePath();
                AbstractC5444k.m9027g(absolutePath, "getAbsolutePath(...)");
                int i8 = Build.VERSION.SDK_INT;
                packageArchiveInfo = i8 < 28 ? packageManager.getPackageArchiveInfo(absolutePath, 134217728) : packageManager.getPackageArchiveInfo(absolutePath, 64);
                if (packageArchiveInfo != null) {
                    throw new IllegalArgumentException("Android could not read the update APK.");
                }
                if (!AbstractC5444k.m9023c(packageArchiveInfo.packageName, context.getPackageName())) {
                    throw new IllegalArgumentException("The downloaded APK is not FrogMode.");
                }
                if (c9384q0.f39607b != null) {
                    if ((i8 >= 28 ? packageArchiveInfo.getLongVersionCode() : packageArchiveInfo.versionCode) != r10.intValue()) {
                        throw new IllegalArgumentException("The APK version does not match the update listing.");
                    }
                    if ((i8 >= 28 ? packageArchiveInfo.getLongVersionCode() : packageArchiveInfo.versionCode) <= 85) {
                        throw new IllegalArgumentException("This APK is not newer than the installed app.");
                    }
                }
                if (!AbstractC5444k.m9023c(packageArchiveInfo.versionName, c9384q0.f39606a)) {
                    throw new IllegalArgumentException("The APK name does not match the update listing.");
                }
                String packageName = context.getPackageName();
                AbstractC5444k.m9027g(packageName, "getPackageName(...)");
                if (i8 >= 28) {
                    packageInfo = packageManager.getPackageInfo(packageName, 134217728);
                    AbstractC5444k.m9025e(packageInfo);
                } else {
                    packageInfo = packageManager.getPackageInfo(packageName, 64);
                    AbstractC5444k.m9025e(packageInfo);
                }
                LinkedHashSet m15130b = AbstractC9022D0.m15130b(packageInfo);
                LinkedHashSet m15130b2 = AbstractC9022D0.m15130b(packageArchiveInfo);
                if (m15130b.isEmpty() || !m15130b2.equals(m15130b)) {
                    throw new IllegalArgumentException("The update was not signed by FrogMode.");
                }
                return file2;
            }
        }
        file = null;
        if (file != null) {
        }
        Context context2 = this.f37665t;
        AbstractC5444k.m9025e(context2);
        C0916o c0916o2 = AbstractC9022D0.f37761a;
        AbstractC5444k.m9028h(c9384q0, "release");
        PackageManager packageManager2 = context2.getPackageManager();
        AbstractC5444k.m9025e(packageManager2);
        String absolutePath2 = file2.getAbsolutePath();
        AbstractC5444k.m9027g(absolutePath2, "getAbsolutePath(...)");
        int i82 = Build.VERSION.SDK_INT;
        if (i82 < 28) {
        }
        if (packageArchiveInfo != null) {
        }
    }
}
