package p380r4;

import p195W6.AbstractC5444k;
import p389s4.EnumC10882d;
import p389s4.EnumC10885g;
import p389s4.InterfaceC10887i;
import p404u4.InterfaceC11312e;

/* renamed from: r4.c */
/* loaded from: classes.dex */
public final class C10776c {

    /* renamed from: a */
    public final InterfaceC10887i f45869a;

    /* renamed from: b */
    public final EnumC10885g f45870b;

    /* renamed from: c */
    public final InterfaceC11312e f45871c;

    /* renamed from: d */
    public final EnumC10882d f45872d;

    /* renamed from: e */
    public final Boolean f45873e;

    /* renamed from: f */
    public final EnumC10774a f45874f;

    /* renamed from: g */
    public final EnumC10774a f45875g;

    public C10776c(InterfaceC10887i interfaceC10887i, EnumC10885g enumC10885g, InterfaceC11312e interfaceC11312e, EnumC10882d enumC10882d, Boolean bool, EnumC10774a enumC10774a, EnumC10774a enumC10774a2) {
        this.f45869a = interfaceC10887i;
        this.f45870b = enumC10885g;
        this.f45871c = interfaceC11312e;
        this.f45872d = enumC10882d;
        this.f45873e = bool;
        this.f45874f = enumC10774a;
        this.f45875g = enumC10774a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10776c)) {
            return false;
        }
        C10776c c10776c = (C10776c) obj;
        c10776c.getClass();
        return AbstractC5444k.m9023c(this.f45869a, c10776c.f45869a) && this.f45870b == c10776c.f45870b && AbstractC5444k.m9023c(this.f45871c, c10776c.f45871c) && this.f45872d == c10776c.f45872d && AbstractC5444k.m9023c(this.f45873e, c10776c.f45873e) && this.f45874f == c10776c.f45874f && this.f45875g == c10776c.f45875g;
    }

    public final int hashCode() {
        InterfaceC10887i interfaceC10887i = this.f45869a;
        int hashCode = (interfaceC10887i != null ? interfaceC10887i.hashCode() : 0) * 31;
        EnumC10885g enumC10885g = this.f45870b;
        int hashCode2 = (hashCode + (enumC10885g != null ? enumC10885g.hashCode() : 0)) * 28629151;
        InterfaceC11312e interfaceC11312e = this.f45871c;
        int hashCode3 = (hashCode2 + (interfaceC11312e != null ? interfaceC11312e.hashCode() : 0)) * 31;
        EnumC10882d enumC10882d = this.f45872d;
        int hashCode4 = (hashCode3 + (enumC10882d != null ? enumC10882d.hashCode() : 0)) * 961;
        Boolean bool = this.f45873e;
        int hashCode5 = (hashCode4 + (bool != null ? bool.hashCode() : 0)) * 961;
        EnumC10774a enumC10774a = this.f45874f;
        int hashCode6 = (hashCode5 + (enumC10774a != null ? enumC10774a.hashCode() : 0)) * 31;
        EnumC10774a enumC10774a2 = this.f45875g;
        return (hashCode6 + (enumC10774a2 != null ? enumC10774a2.hashCode() : 0)) * 31;
    }
}
