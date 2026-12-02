package androidx.compose.foundation.text.modifiers;

import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p104M.C2985e;
import p104M.C2991k;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p180V0.InterfaceC4859h;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;

/* loaded from: classes.dex */
public final class TextStringSimpleElement extends AbstractC1368Y {

    /* renamed from: m */
    public final String f24475m;

    /* renamed from: n */
    public final C3617M f24476n;

    /* renamed from: o */
    public final InterfaceC4859h f24477o;

    /* renamed from: p */
    public final int f24478p;

    /* renamed from: q */
    public final boolean f24479q;

    /* renamed from: r */
    public final int f24480r;

    /* renamed from: s */
    public final int f24481s;

    public TextStringSimpleElement(String str, C3617M c3617m, InterfaceC4859h interfaceC4859h, int i8, boolean z8, int i9, int i10) {
        this.f24475m = str;
        this.f24476n = c3617m;
        this.f24477o = interfaceC4859h;
        this.f24478p = i8;
        this.f24479q = z8;
        this.f24480r = i9;
        this.f24481s = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        textStringSimpleElement.getClass();
        return AbstractC5444k.m9023c(this.f24475m, textStringSimpleElement.f24475m) && AbstractC5444k.m9023c(this.f24476n, textStringSimpleElement.f24476n) && AbstractC5444k.m9023c(this.f24477o, textStringSimpleElement.f24477o) && this.f24478p == textStringSimpleElement.f24478p && this.f24479q == textStringSimpleElement.f24479q && this.f24480r == textStringSimpleElement.f24480r && this.f24481s == textStringSimpleElement.f24481s;
    }

    public final int hashCode() {
        return (((((AbstractC10980c.m17930l(this.f24479q) + ((((this.f24477o.hashCode() + ((this.f24476n.hashCode() + (this.f24475m.hashCode() * 31)) * 31)) * 31) + this.f24478p) * 31)) * 31) + this.f24480r) * 31) + this.f24481s) * 31;
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        C2991k c2991k = new C2991k();
        c2991k.f10818z = this.f24475m;
        c2991k.f10808A = this.f24476n;
        c2991k.f10809B = this.f24477o;
        c2991k.f10810C = this.f24478p;
        c2991k.f10811D = this.f24479q;
        c2991k.f10812E = this.f24480r;
        c2991k.f10813F = this.f24481s;
        return c2991k;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        boolean z8;
        String str;
        String str2;
        boolean z9;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        InterfaceC4859h interfaceC4859h;
        InterfaceC4859h interfaceC4859h2;
        int i12;
        int i13;
        C2991k c2991k = (C2991k) abstractC7737p;
        c2991k.getClass();
        C3617M c3617m = c2991k.f10808A;
        boolean z12 = true;
        C3617M c3617m2 = this.f24476n;
        if (c3617m2 == c3617m) {
            c3617m2.getClass();
        } else if (!c3617m2.f13123a.m6693b(c3617m.f13123a)) {
            z8 = true;
            str = c2991k.f10818z;
            str2 = this.f24475m;
            if (AbstractC5444k.m9023c(str, str2)) {
                c2991k.f10818z = str2;
                c2991k.f10817J = null;
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z13 = !c2991k.f10808A.m6726c(c3617m2);
            c2991k.f10808A = c3617m2;
            i8 = c2991k.f10813F;
            i9 = this.f24481s;
            if (i8 != i9) {
                c2991k.f10813F = i9;
                z13 = true;
            }
            i10 = c2991k.f10812E;
            i11 = this.f24480r;
            if (i10 != i11) {
                c2991k.f10812E = i11;
                z13 = true;
            }
            z10 = c2991k.f10811D;
            z11 = this.f24479q;
            if (z10 != z11) {
                c2991k.f10811D = z11;
                z13 = true;
            }
            interfaceC4859h = c2991k.f10809B;
            interfaceC4859h2 = this.f24477o;
            if (!AbstractC5444k.m9023c(interfaceC4859h, interfaceC4859h2)) {
                c2991k.f10809B = interfaceC4859h2;
                z13 = true;
            }
            i12 = c2991k.f10810C;
            i13 = this.f24478p;
            if (i12 != i13) {
                z12 = z13;
            } else {
                c2991k.f10810C = i13;
            }
            if (!z9 || z12) {
                C2985e m5278y0 = c2991k.m5278y0();
                String str3 = c2991k.f10818z;
                C3617M c3617m3 = c2991k.f10808A;
                InterfaceC4859h interfaceC4859h3 = c2991k.f10809B;
                int i14 = c2991k.f10810C;
                boolean z14 = c2991k.f10811D;
                int i15 = c2991k.f10812E;
                int i16 = c2991k.f10813F;
                m5278y0.f10763a = str3;
                m5278y0.f10764b = c3617m3;
                m5278y0.f10765c = interfaceC4859h3;
                m5278y0.f10766d = i14;
                m5278y0.f10767e = z14;
                m5278y0.f10768f = i15;
                m5278y0.f10769g = i16;
                m5278y0.f10772j = null;
                m5278y0.f10776n = null;
                m5278y0.f10777o = null;
                m5278y0.f10779q = -1;
                m5278y0.f10780r = -1;
                m5278y0.f10778p = AbstractC3489c.m6434N(0, 0, 0, 0);
                m5278y0.f10774l = AbstractC3487a.m6332g(0, 0);
                m5278y0.f10773k = false;
            }
            if (c2991k.f31637y) {
                return;
            }
            if (z9 || (z8 && c2991k.f10816I != null)) {
                AbstractC1382g.m3011l(c2991k);
            }
            if (z9 || z12) {
                AbstractC1382g.m3010k(c2991k);
                AbstractC1382g.m3009j(c2991k);
            }
            if (z8) {
                AbstractC1382g.m3009j(c2991k);
                return;
            }
            return;
        }
        z8 = false;
        str = c2991k.f10818z;
        str2 = this.f24475m;
        if (AbstractC5444k.m9023c(str, str2)) {
        }
        boolean z132 = !c2991k.f10808A.m6726c(c3617m2);
        c2991k.f10808A = c3617m2;
        i8 = c2991k.f10813F;
        i9 = this.f24481s;
        if (i8 != i9) {
        }
        i10 = c2991k.f10812E;
        i11 = this.f24480r;
        if (i10 != i11) {
        }
        z10 = c2991k.f10811D;
        z11 = this.f24479q;
        if (z10 != z11) {
        }
        interfaceC4859h = c2991k.f10809B;
        interfaceC4859h2 = this.f24477o;
        if (!AbstractC5444k.m9023c(interfaceC4859h, interfaceC4859h2)) {
        }
        i12 = c2991k.f10810C;
        i13 = this.f24478p;
        if (i12 != i13) {
        }
        if (!z9) {
        }
        C2985e m5278y02 = c2991k.m5278y0();
        String str32 = c2991k.f10818z;
        C3617M c3617m32 = c2991k.f10808A;
        InterfaceC4859h interfaceC4859h32 = c2991k.f10809B;
        int i142 = c2991k.f10810C;
        boolean z142 = c2991k.f10811D;
        int i152 = c2991k.f10812E;
        int i162 = c2991k.f10813F;
        m5278y02.f10763a = str32;
        m5278y02.f10764b = c3617m32;
        m5278y02.f10765c = interfaceC4859h32;
        m5278y02.f10766d = i142;
        m5278y02.f10767e = z142;
        m5278y02.f10768f = i152;
        m5278y02.f10769g = i162;
        m5278y02.f10772j = null;
        m5278y02.f10776n = null;
        m5278y02.f10777o = null;
        m5278y02.f10779q = -1;
        m5278y02.f10780r = -1;
        m5278y02.f10778p = AbstractC3489c.m6434N(0, 0, 0, 0);
        m5278y02.f10774l = AbstractC3487a.m6332g(0, 0);
        m5278y02.f10773k = false;
        if (c2991k.f31637y) {
        }
    }
}
