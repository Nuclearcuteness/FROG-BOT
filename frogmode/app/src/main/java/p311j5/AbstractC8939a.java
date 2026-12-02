package p311j5;

import java.util.Set;
import p050F6.C1120B;
import p195W6.AbstractC5444k;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p304j$.util.concurrent.ConcurrentHashMap;
import p442z0.AbstractC12295c;

/* renamed from: j5.a */
/* loaded from: classes.dex */
public abstract class AbstractC8939a {

    /* renamed from: a */
    public static final ConcurrentHashMap f37465a = new ConcurrentHashMap();

    /* renamed from: a */
    public static final C7047n m14907a(String str) {
        Object putIfAbsent;
        ConcurrentHashMap concurrentHashMap = f37465a;
        C8940b c8940b = new C8940b(str, C1120B.f3914m);
        Object obj = concurrentHashMap.get(c8940b);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(c8940b, (obj = new C7047n(str)))) != null) {
            obj = putIfAbsent;
        }
        return (C7047n) obj;
    }

    /* renamed from: b */
    public static final C7047n m14908b(String str, Set set) {
        Object putIfAbsent;
        AbstractC5444k.m9028h(set, "options");
        ConcurrentHashMap concurrentHashMap = f37465a;
        C8940b c8940b = new C8940b(str, set);
        Object obj = concurrentHashMap.get(c8940b);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(c8940b, (obj = new C7047n(str, set)))) != null) {
            obj = putIfAbsent;
        }
        return (C7047n) obj;
    }

    /* renamed from: c */
    public static final C7047n m14909c(String str) {
        Object putIfAbsent;
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        ConcurrentHashMap concurrentHashMap = f37465a;
        C8940b c8940b = new C8940b(str, AbstractC12295c.m19518M(enumC7048o));
        Object obj = concurrentHashMap.get(c8940b);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(c8940b, (obj = new C7047n(str, enumC7048o)))) != null) {
            obj = putIfAbsent;
        }
        return (C7047n) obj;
    }
}
