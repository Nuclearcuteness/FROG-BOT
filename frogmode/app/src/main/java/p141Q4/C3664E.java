package p141Q4;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p050F6.C1144m;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;

/* renamed from: Q4.E */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3664E implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13304m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f13305n;

    /* renamed from: o */
    public final /* synthetic */ int f13306o;

    /* renamed from: p */
    public final /* synthetic */ int f13307p;

    /* renamed from: q */
    public final /* synthetic */ int f13308q;

    /* renamed from: r */
    public final /* synthetic */ Object f13309r;

    /* renamed from: s */
    public final /* synthetic */ Object f13310s;

    /* renamed from: t */
    public final /* synthetic */ Object f13311t;

    /* renamed from: u */
    public final /* synthetic */ Object f13312u;

    public /* synthetic */ C3664E(String str, int i8, int i9, EnumC3674O enumC3674O, int i10, boolean z8, String str2, InterfaceC5122Z interfaceC5122Z) {
        this.f13309r = str;
        this.f13306o = i8;
        this.f13307p = i9;
        this.f13311t = enumC3674O;
        this.f13308q = i10;
        this.f13305n = z8;
        this.f13310s = str2;
        this.f13312u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f13304m) {
            case 0:
                C3698v c3698v = (C3698v) obj;
                AbstractC5444k.m9028h(c3698v, "editor");
                CharSequence hint = c3698v.getHint();
                String str = (String) this.f13309r;
                if (!AbstractC5444k.m9023c(hint, str)) {
                    c3698v.setHint(str);
                }
                int currentTextColor = c3698v.getCurrentTextColor();
                int i8 = this.f13306o;
                if (currentTextColor != i8) {
                    c3698v.setTextColor(i8);
                }
                int currentHintTextColor = c3698v.getCurrentHintTextColor();
                int i9 = this.f13307p;
                if (currentHintTextColor != i9) {
                    c3698v.setHintTextColor(i9);
                }
                int inputType = c3698v.getInputType();
                EnumC3674O enumC3674O = (EnumC3674O) this.f13311t;
                if (inputType != AbstractC3673N.m6834c(enumC3674O)) {
                    c3698v.setInputType(AbstractC3673N.m6834c(enumC3674O));
                }
                int imeOptions = c3698v.getImeOptions();
                int i10 = this.f13308q;
                if (imeOptions != i10) {
                    c3698v.setImeOptions(i10);
                }
                boolean isFocusable = c3698v.isFocusable();
                boolean z8 = this.f13305n;
                if (isFocusable != z8) {
                    c3698v.setFocusable(z8);
                }
                if (c3698v.isFocusableInTouchMode() != z8) {
                    c3698v.setFocusableInTouchMode(z8);
                }
                Object tag = c3698v.getTag();
                C3694r c3694r = tag instanceof C3694r ? (C3694r) tag : null;
                if (c3694r != null) {
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) ((InterfaceC5122Z) this.f13312u).getValue();
                    AbstractC5444k.m9028h(interfaceC5042c, "<set-?>");
                    c3694r.f13410n = interfaceC5042c;
                }
                C1144m c1144m = c3694r != null ? c3694r.f13411o : null;
                String str2 = (String) this.f13310s;
                int indexOf = c1144m != null ? c1144m.indexOf(str2) : -1;
                if (indexOf >= 0) {
                    int i11 = indexOf + 1;
                    while (r3 < i11) {
                        if (c1144m != null) {
                        }
                        r3++;
                    }
                } else if (!String.valueOf(c3698v.getText()).equals(str2)) {
                    if (c1144m != null) {
                        c1144m.clear();
                    }
                    int selectionStart = c3698v.getSelectionStart();
                    r3 = selectionStart >= 0 ? selectionStart : 0;
                    c3698v.setText(str2);
                    int length = str2.length();
                    if (r3 > length) {
                        r3 = length;
                    }
                    c3698v.setSelection(r3);
                }
                break;
            default:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                AbstractC5444k.m9028h(abstractC1006T, "$this$layout");
                if (this.f13305n) {
                    AbstractC1007U abstractC1007U = (AbstractC1007U) this.f13311t;
                    Float f8 = (Float) this.f13309r;
                    AbstractC1007U abstractC1007U2 = (AbstractC1007U) this.f13310s;
                    if (f8 == null) {
                        AbstractC1006T.m2110f(0, 0, abstractC1006T, abstractC1007U2);
                        AbstractC1006T.m2110f(0, this.f13306o, abstractC1006T, abstractC1007U);
                    } else {
                        int i12 = abstractC1007U2.f3639n;
                        int i13 = this.f13307p;
                        AbstractC1006T.m2110f(0, (i13 - i12) / 2, abstractC1006T, abstractC1007U2);
                        int i14 = i13 - abstractC1007U.f3639n;
                        AbstractC1007U abstractC1007U3 = (AbstractC1007U) this.f13312u;
                        int i15 = (i14 - (abstractC1007U3 != null ? abstractC1007U3.f3639n : 0)) / 2;
                        int i16 = abstractC1007U2.f3638m;
                        int i17 = this.f13308q;
                        AbstractC1006T.m2110f(i16 + i17, i15, abstractC1006T, abstractC1007U);
                        if (abstractC1007U3 != null) {
                            AbstractC1006T.m2110f(abstractC1007U2.f3638m + i17, i15 + abstractC1007U.f3639n, abstractC1006T, abstractC1007U3);
                        }
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3664E(boolean z8, Float f8, AbstractC1007U abstractC1007U, AbstractC1007U abstractC1007U2, int i8, int i9, AbstractC1007U abstractC1007U3, int i10) {
        this.f13305n = z8;
        this.f13309r = f8;
        this.f13310s = abstractC1007U;
        this.f13311t = abstractC1007U2;
        this.f13306o = i8;
        this.f13307p = i9;
        this.f13312u = abstractC1007U3;
        this.f13308q = i10;
    }
}
