package p304j$.util.concurrent;

import java.util.concurrent.ConcurrentMap;
import java.util.function.BiFunction;
import java.util.function.Function;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Objects;

/* renamed from: j$.util.concurrent.ConcurrentMap$-EL, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class ConcurrentMap$EL {
    public static /* synthetic */ Object compute(ConcurrentMap concurrentMap, Object obj, BiFunction biFunction) {
        return concurrentMap instanceof InterfaceC8556t ? ((InterfaceC8556t) concurrentMap).compute(obj, biFunction) : AbstractC8385a.m14047h(concurrentMap, obj, biFunction);
    }

    public static /* synthetic */ Object merge(ConcurrentMap concurrentMap, Object obj, Object obj2, BiFunction biFunction) {
        return concurrentMap instanceof InterfaceC8556t ? ((InterfaceC8556t) concurrentMap).merge(obj, obj2, biFunction) : AbstractC8385a.m14059t(concurrentMap, obj, obj2, biFunction);
    }

    public static Object computeIfAbsent(ConcurrentMap concurrentMap, Object obj, Function function) {
        Object apply;
        if (concurrentMap instanceof InterfaceC8556t) {
            return ((InterfaceC8556t) concurrentMap).computeIfAbsent(obj, function);
        }
        Objects.requireNonNull(function);
        Object obj2 = concurrentMap.get(obj);
        if (obj2 != null || (apply = function.apply(obj)) == null) {
            return obj2;
        }
        Object putIfAbsent = concurrentMap.putIfAbsent(obj, apply);
        return putIfAbsent == null ? apply : putIfAbsent;
    }

    public static Object computeIfPresent(ConcurrentMap concurrentMap, Object obj, BiFunction biFunction) {
        Object apply;
        if (concurrentMap instanceof InterfaceC8556t) {
            return ((InterfaceC8556t) concurrentMap).computeIfPresent(obj, biFunction);
        }
        Objects.requireNonNull(biFunction);
        while (true) {
            Object obj2 = concurrentMap.get(obj);
            if (obj2 == null) {
                return null;
            }
            apply = biFunction.apply(obj, obj2);
            if (apply == null) {
                if (concurrentMap.remove(obj, obj2)) {
                    break;
                }
            } else if (concurrentMap.replace(obj, obj2, apply)) {
                break;
            }
        }
        return apply;
    }
}
