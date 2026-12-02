package p207Y0;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.TextPaint;
import java.util.ArrayList;
import p137Q0.C3620a;
import p137Q0.C3634o;
import p137Q0.C3637r;
import p235b1.C6308j;
import p333m0.AbstractC10102f;
import p359p0.AbstractC10517Z;
import p359p0.AbstractC10543s;
import p359p0.C10519a0;
import p359p0.C10525d0;
import p359p0.C10544t;
import p359p0.InterfaceC10545u;
import p377r0.AbstractC10743e;

/* renamed from: Y0.i */
/* loaded from: classes3.dex */
public abstract class AbstractC5718i {

    /* renamed from: a */
    public static final C5719j f22670a = new C5719j(false);

    /* renamed from: a */
    public static final void m9524a(C3634o c3634o, InterfaceC10545u interfaceC10545u, AbstractC10543s abstractC10543s, float f8, C10519a0 c10519a0, C6308j c6308j, AbstractC10743e abstractC10743e) {
        interfaceC10545u.mo17011m();
        ArrayList arrayList = c3634o.f13177h;
        if (arrayList.size() <= 1) {
            m9525b(c3634o, interfaceC10545u, abstractC10543s, f8, c10519a0, c6308j, abstractC10743e);
        } else if (abstractC10543s instanceof C10525d0) {
            m9525b(c3634o, interfaceC10545u, abstractC10543s, f8, c10519a0, c6308j, abstractC10743e);
        } else if (abstractC10543s instanceof AbstractC10517Z) {
            int size = arrayList.size();
            float f9 = 0.0f;
            float f10 = 0.0f;
            for (int i8 = 0; i8 < size; i8++) {
                C3637r c3637r = (C3637r) arrayList.get(i8);
                f10 += c3637r.f13185a.m6731b();
                f9 = Math.max(f9, c3637r.f13185a.m6733d());
            }
            Shader mo16870b = ((AbstractC10517Z) abstractC10543s).mo16870b(AbstractC10102f.m16043J(f9, f10));
            Matrix matrix = new Matrix();
            mo16870b.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i9 = 0; i9 < size2; i9++) {
                C3637r c3637r2 = (C3637r) arrayList.get(i9);
                c3637r2.f13185a.m6736g(interfaceC10545u, new C10544t(mo16870b), f8, c10519a0, c6308j, abstractC10743e);
                C3620a c3620a = c3637r2.f13185a;
                interfaceC10545u.mo17008j(0.0f, c3620a.m6731b());
                matrix.setTranslate(0.0f, -c3620a.m6731b());
                mo16870b.setLocalMatrix(matrix);
            }
        }
        interfaceC10545u.mo17009k();
    }

    /* renamed from: b */
    public static final void m9525b(C3634o c3634o, InterfaceC10545u interfaceC10545u, AbstractC10543s abstractC10543s, float f8, C10519a0 c10519a0, C6308j c6308j, AbstractC10743e abstractC10743e) {
        ArrayList arrayList = c3634o.f13177h;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3637r c3637r = (C3637r) arrayList.get(i8);
            c3637r.f13185a.m6736g(interfaceC10545u, abstractC10543s, f8, c10519a0, c6308j, abstractC10743e);
            interfaceC10545u.mo17008j(0.0f, c3637r.f13185a.m6731b());
        }
    }

    /* renamed from: c */
    public static final void m9526c(TextPaint textPaint, float f8) {
        if (Float.isNaN(f8)) {
            return;
        }
        if (f8 < 0.0f) {
            f8 = 0.0f;
        }
        if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f8 * 255));
    }
}
