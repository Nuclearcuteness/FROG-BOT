package p443z1;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p290h4.C7572c;
import p300i5.AbstractC7972S3;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: z1.T */
/* loaded from: classes.dex */
public final class C12316T implements InterfaceC12327c {

    /* renamed from: a */
    public final File f52055a;

    /* renamed from: b */
    public final C12332e0 f52056b;

    /* renamed from: c */
    public final C7572c f52057c;

    /* renamed from: d */
    public final AtomicBoolean f52058d;

    /* renamed from: e */
    public final C10725c f52059e;

    public C12316T(File file, C12332e0 c12332e0, C7572c c7572c) {
        AbstractC5444k.m9028h(c12332e0, "coordinator");
        this.f52055a = file;
        this.f52056b = c12332e0;
        this.f52057c = c7572c;
        this.f52058d = new AtomicBoolean(false);
        this.f52059e = new C10725c();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|(1:(3:10|11|12)(2:32|33))(2:34|(6:36|37|38|40|41|(1:43)(1:44))(2:53|54))|13|14|15|(2:(1:18)|19)(1:21)))|56|6|7|(0)(0)|13|14|15|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078 A[Catch: all -> 0x0079, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0079, blocks: (B:21:0x0078, B:28:0x0089, B:31:0x0086, B:27:0x0081), top: B:7:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13, types: [z1.T] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, z1.Q] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [z1.T] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [z1.r] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19560a(C12350r c12350r, AbstractC3097c abstractC3097c) {
        ?? r02;
        int i8;
        Throwable th;
        C12311N c12311n;
        boolean z8;
        C12316T c12316t;
        try {
            if (abstractC3097c instanceof C12314Q) {
                C12314Q c12314q = (C12314Q) abstractC3097c;
                int i9 = c12314q.f52047u;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c12314q.f52047u = i9 - Integer.MIN_VALUE;
                    r02 = c12314q;
                    Object obj = r02.f52045s;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = r02.f52047u;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (this.f52058d.get()) {
                            throw new IllegalStateException("StorageConnection has already been disposed.");
                        }
                        boolean m17200e = this.f52059e.m17200e();
                        try {
                            C12311N c12311n2 = new C12311N(this.f52055a);
                            try {
                                Boolean valueOf = Boolean.valueOf(m17200e);
                                r02.f52042p = this;
                                r02.f52043q = c12311n2;
                                r02.f52044r = m17200e;
                                r02.f52047u = 1;
                                Object mo360e = c12350r.mo360e(c12311n2, valueOf, r02);
                                if (mo360e == enumC2975a) {
                                    return enumC2975a;
                                }
                                obj = mo360e;
                                z8 = m17200e;
                                c12316t = this;
                                c12311n = c12311n2;
                            } catch (Throwable th2) {
                                th = th2;
                                c12350r = m17200e;
                                r02 = this;
                                c12311n = c12311n2;
                                c12311n.close();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            c12350r = m17200e;
                            r02 = this;
                            if (c12350r != 0) {
                            }
                            throw th;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c12350r = r02.f52044r;
                        c12311n = r02.f52043q;
                        r02 = r02.f52042p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            c12316t = r02;
                            z8 = c12350r;
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                c12311n.close();
                            } catch (Throwable th5) {
                                AbstractC7972S3.m13597l(th, th5);
                            }
                            throw th;
                        }
                    }
                    c12311n.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (z8) {
                        c12316t.f52059e.m17201f(null);
                    }
                    return obj;
                }
            }
            if (i8 != 0) {
            }
            c12311n.close();
            th = null;
            if (th == null) {
            }
        } catch (Throwable th6) {
            th = th6;
            if (c12350r != 0) {
                r02.f52059e.m17201f(null);
            }
            throw th;
        }
        r02 = new C12314Q(this, abstractC3097c);
        Object obj2 = r02.f52045s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = r02.f52047u;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(7:(2:3|(11:5|6|7|(1:(1:(7:11|12|13|14|15|16|(4:18|(3:20|(1:22)(1:28)|(1:24)(2:25|26))|29|30)(1:31))(2:42|43))(1:44))(2:62|(5:64|(2:66|(2:68|69))|70|(1:72)|51)(2:73|74))|45|46|47|48|49|(5:52|14|15|16|(0)(0))|51))|46|47|48|49|(0)|51)|7|(0)(0)|45) */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0118, code lost:
    
        r11 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0119, code lost:
    
        r12 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00db A[Catch: all -> 0x0116, IOException -> 0x0118, TRY_ENTER, TryCatch #0 {IOException -> 0x0118, blocks: (B:18:0x00db, B:20:0x00e1, B:22:0x00e9, B:25:0x00f5, B:26:0x0115, B:28:0x00ee, B:31:0x0123, B:38:0x0130, B:41:0x012d), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0123 A[Catch: all -> 0x0116, IOException -> 0x0118, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0118, blocks: (B:18:0x00db, B:20:0x00e1, B:22:0x00e9, B:25:0x00f5, B:26:0x0115, B:28:0x00ee, B:31:0x0123, B:38:0x0130, B:41:0x012d), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19561b(C12308K c12308k, AbstractC3097c abstractC3097c) {
        C12315S c12315s;
        EnumC2975a enumC2975a;
        ?? r3;
        File file;
        C12316T c12316t;
        InterfaceC10723a interfaceC10723a;
        InterfaceC5044e interfaceC5044e;
        C12318V c12318v;
        Throwable th;
        C12318V c12318v2;
        File file2;
        C12316T c12316t2;
        try {
            try {
                try {
                    if (abstractC3097c instanceof C12315S) {
                        c12315s = (C12315S) abstractC3097c;
                        int i8 = c12315s.f52054v;
                        if ((i8 & Integer.MIN_VALUE) != 0) {
                            c12315s.f52054v = i8 - Integer.MIN_VALUE;
                            Object obj = c12315s.f52052t;
                            enumC2975a = EnumC2975a.f10724m;
                            r3 = c12315s.f52054v;
                            if (r3 != 0) {
                                AbstractC4759u.m7881Y(obj);
                                if (this.f52058d.get()) {
                                    throw new IllegalStateException("StorageConnection has already been disposed.");
                                }
                                File file3 = this.f52055a;
                                File parentFile = file3.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        throw new IOException("Unable to create parent directories of " + file3);
                                    }
                                }
                                c12315s.f52048p = this;
                                c12315s.f52049q = c12308k;
                                C10725c c10725c = this.f52059e;
                                c12315s.f52050r = c10725c;
                                c12315s.f52054v = 1;
                                if (c10725c.m17199d(c12315s) != enumC2975a) {
                                    c12316t = this;
                                    interfaceC10723a = c10725c;
                                    interfaceC5044e = c12308k;
                                }
                                return enumC2975a;
                            }
                            if (r3 != 1) {
                                if (r3 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c12318v2 = c12315s.f52051s;
                                file2 = (File) c12315s.f52050r;
                                interfaceC10723a = (InterfaceC10723a) c12315s.f52049q;
                                c12316t2 = c12315s.f52048p;
                                try {
                                    AbstractC4759u.m7881Y(obj);
                                    try {
                                        c12318v2.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file2.exists()) {
                                        File file4 = c12316t2.f52055a;
                                        if (!(Build.VERSION.SDK_INT >= 26 ? AbstractC12323a.m19563a(file2, file4) : file2.renameTo(file4))) {
                                            throw new IOException("Unable to rename " + file2 + " to " + c12316t2.f52055a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    ((C10725c) interfaceC10723a).m17201f(null);
                                    return C0900B.f3255a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        c12318v2.close();
                                    } catch (Throwable th4) {
                                        AbstractC7972S3.m13597l(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            InterfaceC10723a interfaceC10723a2 = (InterfaceC10723a) c12315s.f52050r;
                            InterfaceC5044e interfaceC5044e2 = (InterfaceC5044e) c12315s.f52049q;
                            c12316t = c12315s.f52048p;
                            AbstractC4759u.m7881Y(obj);
                            interfaceC10723a = interfaceC10723a2;
                            interfaceC5044e = interfaceC5044e2;
                            file = new File(c12316t.f52055a.getAbsolutePath() + ".tmp");
                            c12318v = new C12318V(file);
                            c12315s.f52048p = c12316t;
                            c12315s.f52049q = interfaceC10723a;
                            c12315s.f52050r = file;
                            c12315s.f52051s = c12318v;
                            c12315s.f52054v = 2;
                            if (interfaceC5044e.mo3i(c12318v, c12315s) != enumC2975a) {
                                file2 = file;
                                c12316t2 = c12316t;
                                c12318v2 = c12318v;
                                c12318v2.close();
                                th = null;
                                if (th == null) {
                                }
                            }
                            return enumC2975a;
                        }
                    }
                    c12315s.f52048p = c12316t;
                    c12315s.f52049q = interfaceC10723a;
                    c12315s.f52050r = file;
                    c12315s.f52051s = c12318v;
                    c12315s.f52054v = 2;
                    if (interfaceC5044e.mo3i(c12318v, c12315s) != enumC2975a) {
                    }
                    return enumC2975a;
                } catch (Throwable th5) {
                    th = th5;
                    c12318v2 = c12318v;
                    c12318v2.close();
                    throw th;
                }
                c12318v = new C12318V(file);
            } catch (IOException e3) {
                e = e3;
                if (file.exists()) {
                    file.delete();
                }
                throw e;
            }
            if (r3 != 0) {
            }
            file = new File(c12316t.f52055a.getAbsolutePath() + ".tmp");
        } catch (Throwable th6) {
            ((C10725c) r3).m17201f(null);
            throw th6;
        }
        c12315s = new C12315S(this, abstractC3097c);
        Object obj2 = c12315s.f52052t;
        enumC2975a = EnumC2975a.f10724m;
        r3 = c12315s.f52054v;
    }

    @Override // p443z1.InterfaceC12327c
    public final void close() {
        this.f52058d.set(true);
        this.f52057c.mo15a();
    }
}
