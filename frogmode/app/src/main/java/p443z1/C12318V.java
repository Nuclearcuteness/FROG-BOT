package p443z1;

import java.io.FileOutputStream;
import p019C1.C0435e;
import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;

/* renamed from: z1.V */
/* loaded from: classes.dex */
public final class C12318V extends C12311N {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19562b(Object obj, AbstractC3097c abstractC3097c) {
        C12317U c12317u;
        int i8;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (abstractC3097c instanceof C12317U) {
            c12317u = (C12317U) abstractC3097c;
            int i9 = c12317u.f52064t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12317u.f52064t = i9 - Integer.MIN_VALUE;
                Object obj2 = c12317u.f52062r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12317u.f52064t;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    if (this.f52036b.get()) {
                        throw new IllegalStateException("This scope has already been closed.");
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.f52035a);
                    try {
                        C0435e c0435e = C0435e.f1540a;
                        C12338h0 c12338h0 = new C12338h0(fileOutputStream3);
                        c12317u.f52060p = fileOutputStream3;
                        c12317u.f52061q = fileOutputStream3;
                        c12317u.f52064t = 1;
                        c0435e.m1039c(obj, c12338h0);
                        if (c0900b == enumC2975a) {
                            return enumC2975a;
                        }
                        fileOutputStream2 = fileOutputStream3;
                        fileOutputStream = fileOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream3;
                        throw th;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fileOutputStream2 = c12317u.f52061q;
                    fileOutputStream = c12317u.f52060p;
                    try {
                        AbstractC4759u.m7881Y(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            AbstractC3488b.m6408s(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                AbstractC3488b.m6408s(fileOutputStream, null);
                return c0900b;
            }
        }
        c12317u = new C12317U(this, abstractC3097c);
        Object obj22 = c12317u.f52062r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12317u.f52064t;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        fileOutputStream2.getFD().sync();
        AbstractC3488b.m6408s(fileOutputStream, null);
        return c0900b2;
    }
}
