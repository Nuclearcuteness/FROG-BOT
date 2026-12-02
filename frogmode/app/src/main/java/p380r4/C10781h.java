package p380r4;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.List;
import p009B0.C0307x;
import p106M1.AbstractC2997b;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7719z;
import p349o.AbstractC10303E;
import p363p4.C10615c;
import p389s4.EnumC10882d;
import p389s4.EnumC10885g;
import p389s4.InterfaceC10887i;
import p395t2.AbstractC10980c;
import p404u4.InterfaceC11312e;
import p449z7.C12503x;

/* renamed from: r4.h */
/* loaded from: classes.dex */
public final class C10781h {

    /* renamed from: A */
    public final C10776c f45903A;

    /* renamed from: B */
    public final C10775b f45904B;

    /* renamed from: a */
    public final Context f45905a;

    /* renamed from: b */
    public final Object f45906b;

    /* renamed from: c */
    public final C0307x f45907c;

    /* renamed from: d */
    public final C10615c f45908d;

    /* renamed from: e */
    public final String f45909e;

    /* renamed from: f */
    public final Bitmap.Config f45910f;

    /* renamed from: g */
    public final EnumC10882d f45911g;

    /* renamed from: h */
    public final List f45912h;

    /* renamed from: i */
    public final InterfaceC11312e f45913i;

    /* renamed from: j */
    public final C12503x f45914j;

    /* renamed from: k */
    public final C10790q f45915k;

    /* renamed from: l */
    public final boolean f45916l;

    /* renamed from: m */
    public final boolean f45917m;

    /* renamed from: n */
    public final boolean f45918n;

    /* renamed from: o */
    public final boolean f45919o;

    /* renamed from: p */
    public final EnumC10774a f45920p;

    /* renamed from: q */
    public final EnumC10774a f45921q;

    /* renamed from: r */
    public final EnumC10774a f45922r;

    /* renamed from: s */
    public final AbstractC7719z f45923s;

    /* renamed from: t */
    public final AbstractC7719z f45924t;

    /* renamed from: u */
    public final AbstractC7719z f45925u;

    /* renamed from: v */
    public final AbstractC7719z f45926v;

    /* renamed from: w */
    public final AbstractC2997b f45927w;

    /* renamed from: x */
    public final InterfaceC10887i f45928x;

    /* renamed from: y */
    public final EnumC10885g f45929y;

    /* renamed from: z */
    public final C10788o f45930z;

    public C10781h(Context context, Object obj, C0307x c0307x, C10615c c10615c, String str, Bitmap.Config config, EnumC10882d enumC10882d, List list, InterfaceC11312e interfaceC11312e, C12503x c12503x, C10790q c10790q, boolean z8, boolean z9, boolean z10, boolean z11, EnumC10774a enumC10774a, EnumC10774a enumC10774a2, EnumC10774a enumC10774a3, AbstractC7719z abstractC7719z, AbstractC7719z abstractC7719z2, AbstractC7719z abstractC7719z3, AbstractC7719z abstractC7719z4, AbstractC2997b abstractC2997b, InterfaceC10887i interfaceC10887i, EnumC10885g enumC10885g, C10788o c10788o, C10776c c10776c, C10775b c10775b) {
        this.f45905a = context;
        this.f45906b = obj;
        this.f45907c = c0307x;
        this.f45908d = c10615c;
        this.f45909e = str;
        this.f45910f = config;
        this.f45911g = enumC10882d;
        this.f45912h = list;
        this.f45913i = interfaceC11312e;
        this.f45914j = c12503x;
        this.f45915k = c10790q;
        this.f45916l = z8;
        this.f45917m = z9;
        this.f45918n = z10;
        this.f45919o = z11;
        this.f45920p = enumC10774a;
        this.f45921q = enumC10774a2;
        this.f45922r = enumC10774a3;
        this.f45923s = abstractC7719z;
        this.f45924t = abstractC7719z2;
        this.f45925u = abstractC7719z3;
        this.f45926v = abstractC7719z4;
        this.f45927w = abstractC2997b;
        this.f45928x = interfaceC10887i;
        this.f45929y = enumC10885g;
        this.f45930z = c10788o;
        this.f45903A = c10776c;
        this.f45904B = c10775b;
    }

    /* renamed from: a */
    public static C10780g m17339a(C10781h c10781h) {
        Context context = c10781h.f45905a;
        c10781h.getClass();
        return new C10780g(c10781h, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10781h)) {
            return false;
        }
        C10781h c10781h = (C10781h) obj;
        return AbstractC5444k.m9023c(this.f45905a, c10781h.f45905a) && this.f45906b.equals(c10781h.f45906b) && AbstractC5444k.m9023c(this.f45907c, c10781h.f45907c) && AbstractC5444k.m9023c(this.f45908d, c10781h.f45908d) && AbstractC5444k.m9023c(this.f45909e, c10781h.f45909e) && this.f45910f == c10781h.f45910f && this.f45911g == c10781h.f45911g && AbstractC5444k.m9023c(this.f45912h, c10781h.f45912h) && AbstractC5444k.m9023c(this.f45913i, c10781h.f45913i) && AbstractC5444k.m9023c(this.f45914j, c10781h.f45914j) && this.f45915k.equals(c10781h.f45915k) && this.f45916l == c10781h.f45916l && this.f45917m == c10781h.f45917m && this.f45918n == c10781h.f45918n && this.f45919o == c10781h.f45919o && this.f45920p == c10781h.f45920p && this.f45921q == c10781h.f45921q && this.f45922r == c10781h.f45922r && AbstractC5444k.m9023c(this.f45923s, c10781h.f45923s) && AbstractC5444k.m9023c(this.f45924t, c10781h.f45924t) && AbstractC5444k.m9023c(this.f45925u, c10781h.f45925u) && AbstractC5444k.m9023c(this.f45926v, c10781h.f45926v) && AbstractC5444k.m9023c(this.f45927w, c10781h.f45927w) && this.f45928x.equals(c10781h.f45928x) && this.f45929y == c10781h.f45929y && this.f45930z.equals(c10781h.f45930z) && this.f45903A.equals(c10781h.f45903A) && AbstractC5444k.m9023c(this.f45904B, c10781h.f45904B);
    }

    public final int hashCode() {
        int hashCode = (this.f45906b.hashCode() + (this.f45905a.hashCode() * 31)) * 31;
        C0307x c0307x = this.f45907c;
        int hashCode2 = (hashCode + (c0307x != null ? c0307x.hashCode() : 0)) * 961;
        C10615c c10615c = this.f45908d;
        int hashCode3 = (hashCode2 + (c10615c != null ? c10615c.hashCode() : 0)) * 31;
        String str = this.f45909e;
        return this.f45904B.hashCode() + ((this.f45903A.hashCode() + ((this.f45930z.f45950m.hashCode() + ((this.f45929y.hashCode() + ((this.f45928x.hashCode() + ((this.f45927w.hashCode() + ((this.f45926v.hashCode() + ((this.f45925u.hashCode() + ((this.f45924t.hashCode() + ((this.f45923s.hashCode() + ((this.f45922r.hashCode() + ((this.f45921q.hashCode() + ((this.f45920p.hashCode() + ((AbstractC10980c.m17930l(this.f45919o) + ((AbstractC10980c.m17930l(this.f45918n) + ((AbstractC10980c.m17930l(this.f45917m) + ((AbstractC10980c.m17930l(this.f45916l) + ((this.f45915k.f45959a.hashCode() + ((((this.f45913i.hashCode() + AbstractC10303E.m16462p((this.f45911g.hashCode() + ((this.f45910f.hashCode() + ((hashCode3 + (str != null ? str.hashCode() : 0)) * 31)) * 961)) * 29791, 31, this.f45912h)) * 31) + Arrays.hashCode(this.f45914j.f52722m)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * (-1807454463))) * 31);
    }
}
