package dev.chrisbanes.haze;

import p015B6.C0377o;
import p015B6.C0378p;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.InterfaceC7738q;

/* renamed from: dev.chrisbanes.haze.a */
/* loaded from: classes3.dex */
public abstract class AbstractC6912a {
    /* renamed from: a */
    public static final InterfaceC7738q m12214a(InterfaceC7738q interfaceC7738q, C0377o c0377o, C0378p c0378p, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        AbstractC5444k.m9028h(c0377o, "state");
        AbstractC5444k.m9028h(c0378p, "style");
        return interfaceC7738q.mo483j(new HazeEffectNodeElement(c0377o, c0378p, interfaceC5042c));
    }
}
