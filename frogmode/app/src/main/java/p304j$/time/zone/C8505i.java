package p304j$.time.zone;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.security.AccessController;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;
import p304j$.util.Objects;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.zone.i */
/* loaded from: classes2.dex */
public final class C8505i {

    /* renamed from: b */
    public static final CopyOnWriteArrayList f36383b;

    /* renamed from: c */
    public static final ConcurrentHashMap f36384c;

    /* renamed from: d */
    public static volatile Set f36385d;

    /* renamed from: a */
    public final Set f36386a;

    static {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        f36383b = copyOnWriteArrayList;
        f36384c = new ConcurrentHashMap(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, 0.75f, 2);
        ArrayList arrayList = new ArrayList();
        AccessController.doPrivileged(new C8504h(arrayList));
        copyOnWriteArrayList.addAll(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static C8502f m14396a(String str) {
        Objects.m14410a(str, "zoneId");
        ConcurrentHashMap concurrentHashMap = f36384c;
        C8505i c8505i = (C8505i) concurrentHashMap.get(str);
        if (c8505i == null) {
            if (concurrentHashMap.isEmpty()) {
                throw new C8503g("No time-zone data files registered");
            }
            throw new C8503g("Unknown time-zone ID: ".concat(str));
        }
        if (c8505i.f36386a.contains(str)) {
            return new C8502f(TimeZone.getTimeZone(str));
        }
        throw new C8503g("Not a built-in time zone: ".concat(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m14397b(C8505i c8505i) {
        Objects.m14410a(c8505i, "provider");
        synchronized (C8505i.class) {
            try {
                for (String str : c8505i.f36386a) {
                    Objects.m14410a(str, "zoneId");
                    if (((C8505i) f36384c.putIfAbsent(str, c8505i)) != null) {
                        throw new C8503g("Unable to register zone as one already registered with that ID: " + str + ", currently loading from provider: " + c8505i);
                    }
                }
                f36385d = Collections.unmodifiableSet(new HashSet(f36384c.keySet()));
            } catch (Throwable th) {
                throw th;
            }
        }
        f36383b.add(c8505i);
    }

    public C8505i() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : TimeZone.getAvailableIDs()) {
            linkedHashSet.add(str);
        }
        this.f36386a = Collections.unmodifiableSet(linkedHashSet);
    }
}
