package p266e7;

import java.util.Iterator;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p259d7.InterfaceC6902m;

/* renamed from: e7.c */
/* loaded from: classes3.dex */
public final class C7036c implements InterfaceC6902m {

    /* renamed from: a */
    public final CharSequence f28363a;

    /* renamed from: b */
    public final int f28364b;

    /* renamed from: c */
    public final InterfaceC5044e f28365c;

    public C7036c(CharSequence charSequence, int i8, InterfaceC5044e interfaceC5044e) {
        AbstractC5444k.m9028h(charSequence, "input");
        this.f28363a = charSequence;
        this.f28364b = i8;
        this.f28365c = interfaceC5044e;
    }

    @Override // p259d7.InterfaceC6902m
    public final Iterator iterator() {
        return new C7035b(this);
    }
}
