package p380r4;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7719z;
import p389s4.EnumC10882d;
import p395t2.AbstractC10980c;
import p404u4.InterfaceC11312e;

/* renamed from: r4.b */
/* loaded from: classes.dex */
public final class C10775b {

    /* renamed from: a */
    public final AbstractC7719z f45854a;

    /* renamed from: b */
    public final AbstractC7719z f45855b;

    /* renamed from: c */
    public final AbstractC7719z f45856c;

    /* renamed from: d */
    public final AbstractC7719z f45857d;

    /* renamed from: e */
    public final InterfaceC11312e f45858e;

    /* renamed from: f */
    public final EnumC10882d f45859f;

    /* renamed from: g */
    public final Bitmap.Config f45860g;

    /* renamed from: h */
    public final boolean f45861h;

    /* renamed from: i */
    public final boolean f45862i;

    /* renamed from: j */
    public final Drawable f45863j;

    /* renamed from: k */
    public final Drawable f45864k;

    /* renamed from: l */
    public final Drawable f45865l;

    /* renamed from: m */
    public final EnumC10774a f45866m;

    /* renamed from: n */
    public final EnumC10774a f45867n;

    /* renamed from: o */
    public final EnumC10774a f45868o;

    public C10775b(AbstractC7719z abstractC7719z, AbstractC7719z abstractC7719z2, AbstractC7719z abstractC7719z3, AbstractC7719z abstractC7719z4, InterfaceC11312e interfaceC11312e, EnumC10882d enumC10882d, Bitmap.Config config, boolean z8, boolean z9, Drawable drawable, Drawable drawable2, Drawable drawable3, EnumC10774a enumC10774a, EnumC10774a enumC10774a2, EnumC10774a enumC10774a3) {
        this.f45854a = abstractC7719z;
        this.f45855b = abstractC7719z2;
        this.f45856c = abstractC7719z3;
        this.f45857d = abstractC7719z4;
        this.f45858e = interfaceC11312e;
        this.f45859f = enumC10882d;
        this.f45860g = config;
        this.f45861h = z8;
        this.f45862i = z9;
        this.f45863j = drawable;
        this.f45864k = drawable2;
        this.f45865l = drawable3;
        this.f45866m = enumC10774a;
        this.f45867n = enumC10774a2;
        this.f45868o = enumC10774a3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10775b)) {
            return false;
        }
        C10775b c10775b = (C10775b) obj;
        return AbstractC5444k.m9023c(this.f45854a, c10775b.f45854a) && AbstractC5444k.m9023c(this.f45855b, c10775b.f45855b) && AbstractC5444k.m9023c(this.f45856c, c10775b.f45856c) && AbstractC5444k.m9023c(this.f45857d, c10775b.f45857d) && AbstractC5444k.m9023c(this.f45858e, c10775b.f45858e) && this.f45859f == c10775b.f45859f && this.f45860g == c10775b.f45860g && this.f45861h == c10775b.f45861h && this.f45862i == c10775b.f45862i && AbstractC5444k.m9023c(this.f45863j, c10775b.f45863j) && AbstractC5444k.m9023c(this.f45864k, c10775b.f45864k) && AbstractC5444k.m9023c(this.f45865l, c10775b.f45865l) && this.f45866m == c10775b.f45866m && this.f45867n == c10775b.f45867n && this.f45868o == c10775b.f45868o;
    }

    public final int hashCode() {
        int m17930l = (AbstractC10980c.m17930l(this.f45862i) + ((AbstractC10980c.m17930l(this.f45861h) + ((this.f45860g.hashCode() + ((this.f45859f.hashCode() + ((this.f45858e.hashCode() + ((this.f45857d.hashCode() + ((this.f45856c.hashCode() + ((this.f45855b.hashCode() + (this.f45854a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Drawable drawable = this.f45863j;
        int hashCode = (m17930l + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Drawable drawable2 = this.f45864k;
        int hashCode2 = (hashCode + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Drawable drawable3 = this.f45865l;
        return this.f45868o.hashCode() + ((this.f45867n.hashCode() + ((this.f45866m.hashCode() + ((hashCode2 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
