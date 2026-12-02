package p443z1;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import p019C1.C0433c;
import p019C1.C0435e;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;

/* renamed from: z1.N */
/* loaded from: classes.dex */
public class C12311N implements InterfaceC12327c {

    /* renamed from: a */
    public final File f52035a;

    /* renamed from: b */
    public final AtomicBoolean f52036b = new AtomicBoolean(false);

    public C12311N(File file) {
        this.f52035a = file;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(5:11|12|13|14|15)(2:25|26))(3:27|28|29))(2:40|(6:44|45|47|48|(1:50)|51)(2:42|43))|30|31))|69|6|7|(0)(0)|30|31|(3:(1:21)|(1:36)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0070, code lost:
    
        r9 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [z1.N] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m19559a(C12311N c12311n, AbstractC3097c abstractC3097c) {
        C12310M c12310m;
        ?? r22;
        Throwable th;
        Closeable closeable;
        Throwable th2;
        Closeable closeable2;
        FileInputStream fileInputStream;
        if (abstractC3097c instanceof C12310M) {
            c12310m = (C12310M) abstractC3097c;
            int i8 = c12310m.f52034t;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c12310m.f52034t = i8 - Integer.MIN_VALUE;
                Object obj = c12310m.f52032r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                r22 = c12310m.f52034t;
                C0435e c0435e = C0435e.f1540a;
                boolean z8 = true;
                if (r22 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (c12311n.f52036b.get()) {
                        throw new IllegalStateException("This scope has already been closed.");
                    }
                    try {
                        fileInputStream = new FileInputStream(c12311n.f52035a);
                    } catch (FileNotFoundException unused) {
                        if (!c12311n.f52035a.exists()) {
                            return new C0433c(z8);
                        }
                        FileInputStream fileInputStream2 = new FileInputStream(c12311n.f52035a);
                        try {
                            c12310m.f52030p = fileInputStream2;
                            c12310m.f52031q = null;
                            c12310m.f52034t = 2;
                            C0433c m1038b = c0435e.m1038b(fileInputStream2);
                            if (m1038b != enumC2975a) {
                                obj = m1038b;
                                closeable = fileInputStream2;
                                AbstractC3488b.m6408s(closeable, null);
                                return obj;
                            }
                            return enumC2975a;
                        } catch (Throwable th3) {
                            th = th3;
                            closeable = fileInputStream2;
                            throw th2;
                        }
                    }
                    try {
                        c12310m.f52030p = c12311n;
                        c12310m.f52031q = fileInputStream;
                        c12310m.f52034t = 1;
                        C0433c m1038b2 = c0435e.m1038b(fileInputStream);
                        if (m1038b2 != enumC2975a) {
                            closeable2 = fileInputStream;
                            obj = m1038b2;
                        }
                        return enumC2975a;
                    } catch (Throwable th4) {
                        r22 = c12311n;
                        closeable2 = fileInputStream;
                        th2 = th4;
                        throw th2;
                    }
                }
                if (r22 != 1) {
                    if (r22 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    closeable = (Closeable) c12310m.f52030p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        AbstractC3488b.m6408s(closeable, null);
                        return obj;
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            throw th2;
                        } finally {
                        }
                    }
                }
                closeable2 = c12310m.f52031q;
                r22 = (C12311N) c12310m.f52030p;
                try {
                    AbstractC4759u.m7881Y(obj);
                } catch (Throwable th6) {
                    th2 = th6;
                    try {
                        throw th2;
                    } finally {
                    }
                }
                AbstractC3488b.m6408s(closeable2, null);
                return obj;
            }
        }
        c12310m = new C12310M(c12311n, abstractC3097c);
        Object obj2 = c12310m.f52032r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        r22 = c12310m.f52034t;
        C0435e c0435e2 = C0435e.f1540a;
        boolean z82 = true;
        if (r22 != 0) {
        }
        AbstractC3488b.m6408s(closeable2, null);
        return obj2;
    }

    @Override // p443z1.InterfaceC12327c
    public final void close() {
        this.f52036b.set(true);
    }
}
