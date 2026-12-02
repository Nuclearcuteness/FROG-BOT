package p091K4;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import p195W6.AbstractC5444k;
import p304j$.util.Map;
import p320k5.C9356n;

/* renamed from: K4.I4 */
/* loaded from: classes.dex */
public final class C2110I4 extends LinkedHashMap implements Map {

    /* renamed from: m */
    public final /* synthetic */ int f7653m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2110I4(int i8, float f8, boolean z8, int i9) {
        super(i8, f8, z8);
        this.f7653m = i9;
    }

    @Override // java.util.HashMap, java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        int i8 = this.f7653m;
        return Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.HashMap, java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        int i8 = this.f7653m;
        return Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.HashMap, java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        int i8 = this.f7653m;
        return Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        switch (this.f7653m) {
            case 0:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            case 1:
                if (obj instanceof Integer) {
                    return super.containsKey((Integer) obj);
                }
                return false;
            default:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        switch (this.f7653m) {
            case 0:
                if (obj instanceof String) {
                    return super.containsValue((String) obj);
                }
                return false;
            case 1:
                if (obj instanceof C2567p7) {
                    return super.containsValue((C2567p7) obj);
                }
                return false;
            default:
                if (obj instanceof C9356n) {
                    return super.containsValue((C9356n) obj);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map, p304j$.util.Map
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        int i8 = this.f7653m;
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        switch (this.f7653m) {
            case 0:
                if (obj instanceof String) {
                    return (String) super.get((String) obj);
                }
                return null;
            case 1:
                if (obj instanceof Integer) {
                    return (C2567p7) super.get((Integer) obj);
                }
                return null;
            default:
                if (obj instanceof String) {
                    return (C9356n) super.get((String) obj);
                }
                return null;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map, p304j$.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.f7653m) {
            case 0:
                return !(obj instanceof String) ? obj2 : (String) Map.CC.$default$getOrDefault(this, (String) obj, (String) obj2);
            case 1:
                return !(obj instanceof Integer) ? obj2 : (C2567p7) Map.CC.$default$getOrDefault(this, (Integer) obj, (C2567p7) obj2);
            default:
                return !(obj instanceof String) ? obj2 : (C9356n) Map.CC.$default$getOrDefault(this, (String) obj, (C9356n) obj2);
        }
    }

    @Override // java.util.HashMap, java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        int i8 = this.f7653m;
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.HashMap, java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        int i8 = this.f7653m;
        return Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        switch (this.f7653m) {
            case 0:
                if (obj instanceof String) {
                    return (String) super.remove((String) obj);
                }
                return null;
            case 1:
                if (obj instanceof Integer) {
                    return (C2567p7) super.remove((Integer) obj);
                }
                return null;
            default:
                if (obj instanceof String) {
                    return (C9356n) super.remove((String) obj);
                }
                return null;
        }
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        switch (this.f7653m) {
            case 0:
                AbstractC5444k.m9028h(entry, "eldest");
                if (super.size() > 512) {
                }
                break;
            case 1:
                if (super.size() > 100) {
                }
                break;
            default:
                if (super.size() > 800) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.Map, p304j$.util.Map
    public final /* synthetic */ Object replace(Object obj, Object obj2) {
        int i8 = this.f7653m;
        return Map.CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map, p304j$.util.Map
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        int i8 = this.f7653m;
        Map.CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.HashMap, java.util.Map, p304j$.util.Map
    public final /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        int i8 = this.f7653m;
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override // java.util.HashMap, java.util.Map, p304j$.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.f7653m) {
            case 0:
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return Map.CC.$default$remove(this, (String) obj, (String) obj2);
                }
                return false;
            case 1:
                if ((obj instanceof Integer) && (obj2 instanceof C2567p7)) {
                    return Map.CC.$default$remove(this, (Integer) obj, (C2567p7) obj2);
                }
                return false;
            default:
                if ((obj instanceof String) && (obj2 instanceof C9356n)) {
                    return Map.CC.$default$remove(this, (String) obj, (C9356n) obj2);
                }
                return false;
        }
    }
}
