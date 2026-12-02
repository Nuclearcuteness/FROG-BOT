package com.google.android.gms.internal.cast;

import android.text.TextUtils;
import p003A2.C0047P;
import p007A7.C0178b;
import p049F5.AbstractC1099g;
import p049F5.C1096d;
import p049F5.InterfaceC1101i;
import p134P5.AbstractC3556s;

/* renamed from: com.google.android.gms.internal.cast.S1 */
/* loaded from: classes3.dex */
public final class C6642S1 implements InterfaceC1101i {

    /* renamed from: m */
    public final /* synthetic */ C0178b f26882m;

    public /* synthetic */ C6642S1(C0178b c0178b) {
        this.f26882m = c0178b;
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: a */
    public void mo1068a(AbstractC1099g abstractC1099g, int i8) {
        C0047P c0047p = new C0047P(8, 8);
        c0047p.f106o = Integer.valueOf(i8);
        C6676a3 c6676a3 = new C6676a3(c0047p);
        C0178b c0178b = this.f26882m;
        C0178b.m427A(c0178b, c6676a3);
        c0178b.m429C();
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: g */
    public void mo1072g(AbstractC1099g abstractC1099g, int i8) {
        C0047P c0047p = new C0047P(9, 8);
        c0047p.f106o = Integer.valueOf(i8);
        C0178b c0178b = this.f26882m;
        c0047p.f107p = Boolean.valueOf(((BinderC6681c) c0178b.f633n).f26969h == 2);
        C0178b.m427A(c0178b, new C6676a3(c0047p));
        c0178b.m429C();
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: h */
    public void mo1073h(AbstractC1099g abstractC1099g, String str) {
        C6676a3 c6676a3 = new C6676a3(new C0047P(4, 8));
        C0178b c0178b = this.f26882m;
        C0178b.m427A(c0178b, c6676a3);
        C6671Z2 c6671z2 = (C6671Z2) c0178b.f634o;
        AbstractC3556s.m6544e(c6671z2);
        c6671z2.m11907a((C1096d) abstractC1099g);
        C6671Z2 c6671z22 = (C6671Z2) c0178b.f634o;
        AbstractC3556s.m6544e(c6671z22);
        String str2 = c6671z22.f26946k;
        if (str2 == null) {
            c6671z22.f26946k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            c6671z22.m11908b(4);
        }
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: i */
    public void mo1074i(AbstractC1099g abstractC1099g, String str) {
        C6676a3 c6676a3 = new C6676a3(new C0047P(7, 8));
        C0178b c0178b = this.f26882m;
        C0178b.m427A(c0178b, c6676a3);
        C6671Z2 c6671z2 = (C6671Z2) c0178b.f634o;
        AbstractC3556s.m6544e(c6671z2);
        c6671z2.m11907a((C1096d) abstractC1099g);
        C6671Z2 c6671z22 = (C6671Z2) c0178b.f634o;
        AbstractC3556s.m6544e(c6671z22);
        String str2 = c6671z22.f26946k;
        if (str2 == null) {
            c6671z22.f26946k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            c6671z22.m11908b(4);
        }
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: o */
    public /* bridge */ /* synthetic */ void mo1076o(AbstractC1099g abstractC1099g) {
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: p */
    public /* bridge */ /* synthetic */ void mo1077p(AbstractC1099g abstractC1099g, boolean z8) {
        C6676a3 c6676a3 = new C6676a3(new C0047P(4, 8));
        C0178b c0178b = this.f26882m;
        C0178b.m427A(c0178b, c6676a3);
        C6671Z2 c6671z2 = (C6671Z2) c0178b.f634o;
        AbstractC3556s.m6544e(c6671z2);
        c6671z2.m11907a((C1096d) abstractC1099g);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: r */
    public void mo1078r(AbstractC1099g abstractC1099g, int i8) {
        C0047P c0047p = new C0047P(6, 8);
        c0047p.f106o = Integer.valueOf(i8);
        C6676a3 c6676a3 = new C6676a3(c0047p);
        C0178b c0178b = this.f26882m;
        C0178b.m427A(c0178b, c6676a3);
        C6671Z2 c6671z2 = (C6671Z2) c0178b.f634o;
        AbstractC3556s.m6544e(c6671z2);
        c6671z2.m11907a((C1096d) abstractC1099g);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: t */
    public void mo1080t(AbstractC1099g abstractC1099g) {
        C1096d c1096d = (C1096d) abstractC1099g;
        C0047P c0047p = new C0047P(2, 8);
        C0178b c0178b = this.f26882m;
        c0047p.f107p = Boolean.valueOf(((BinderC6681c) c0178b.f633n).f26969h == 2);
        C0178b.m427A(c0178b, new C6676a3(c0047p));
        C6671Z2 c6671z2 = (C6671Z2) c0178b.f634o;
        AbstractC3556s.m6544e(c6671z2);
        c6671z2.m11907a(c1096d);
        c1096d.f3898l = (C6642S1) c0178b.f635p;
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: w */
    public void mo1083w(AbstractC1099g abstractC1099g, int i8) {
        C0047P c0047p = new C0047P(5, 8);
        c0047p.f106o = Integer.valueOf(i8);
        C6676a3 c6676a3 = new C6676a3(c0047p);
        C0178b c0178b = this.f26882m;
        C0178b.m427A(c0178b, c6676a3);
        c0178b.m429C();
    }
}
