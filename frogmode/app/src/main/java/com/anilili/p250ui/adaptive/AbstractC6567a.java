package com.anilili.p250ui.adaptive;

import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import p008B.AbstractC0203L;
import p141Q4.C3699w;
import p141Q4.C3700x;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.InterfaceC7738q;

/* renamed from: com.anilili.ui.adaptive.a */
/* loaded from: classes.dex */
public abstract class AbstractC6567a {
    /* renamed from: a */
    public static final C3699w m11594a(C5155q c5155q) {
        Object m506g = AbstractC0203L.m506g(-1035262745, 1849434622, c5155q);
        if (m506g == C5145l.f20694a) {
            m506g = new C3699w();
            c5155q.m8525i0(m506g);
        }
        C3699w c3699w = (C3699w) m506g;
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        return c3699w;
    }

    /* renamed from: b */
    public static final InterfaceC7738q m11595b(long j8, C3699w c3699w, InterfaceC7738q interfaceC7738q) {
        AbstractC5444k.m9028h(interfaceC7738q, "$this$tvFocusHandoff");
        return c3699w == null ? interfaceC7738q : AbstractC6097a.m10269b(interfaceC7738q, new C3700x(j8, c3699w, interfaceC7738q));
    }

    /* renamed from: c */
    public static final InterfaceC7738q m11596c(InterfaceC7738q interfaceC7738q, C3699w c3699w) {
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        return c3699w == null ? interfaceC7738q : AbstractC6093a.m10257b(interfaceC7738q, c3699w.f13422a).mo483j(new TvFocusTargetElement(c3699w));
    }
}
