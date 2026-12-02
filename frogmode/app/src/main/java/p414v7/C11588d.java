package p414v7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5444k;

/* renamed from: v7.d */
/* loaded from: classes.dex */
public final class C11588d extends AbstractC11610o {

    /* renamed from: b */
    public final /* synthetic */ int f49221b;

    /* renamed from: c */
    public final AbstractC11564H f49222c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11588d(KSerializer kSerializer, int i8) {
        super(kSerializer);
        this.f49221b = i8;
        switch (i8) {
            case 1:
                super(kSerializer);
                SerialDescriptor descriptor = kSerializer.getDescriptor();
                AbstractC5444k.m9028h(descriptor, "elementDesc");
                this.f49222c = new C11586c(descriptor, 1);
                break;
            default:
                AbstractC5444k.m9028h(kSerializer, "element");
                SerialDescriptor descriptor2 = kSerializer.getDescriptor();
                AbstractC5444k.m9028h(descriptor2, "elementDesc");
                this.f49222c = new C11586c(descriptor2, 0);
                break;
        }
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: a */
    public final Object mo18845a() {
        switch (this.f49221b) {
            case 0:
                return new ArrayList();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: b */
    public final int mo18846b(Object obj) {
        switch (this.f49221b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                AbstractC5444k.m9028h(arrayList, "<this>");
                return arrayList.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                AbstractC5444k.m9028h(linkedHashSet, "<this>");
                return linkedHashSet.size();
        }
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: c */
    public final Iterator mo18847c(Object obj) {
        Collection collection = (Collection) obj;
        AbstractC5444k.m9028h(collection, "<this>");
        return collection.iterator();
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        Collection collection = (Collection) obj;
        AbstractC5444k.m9028h(collection, "<this>");
        return collection.size();
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        switch (this.f49221b) {
            case 0:
                AbstractC5444k.m9028h(null, "<this>");
                return new ArrayList((Collection) null);
            default:
                AbstractC5444k.m9028h(null, "<this>");
                return new LinkedHashSet((Collection) null);
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        switch (this.f49221b) {
        }
        return (C11586c) this.f49222c;
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: h */
    public final Object mo18848h(Object obj) {
        switch (this.f49221b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                AbstractC5444k.m9028h(arrayList, "<this>");
                return arrayList;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                AbstractC5444k.m9028h(linkedHashSet, "<this>");
                return linkedHashSet;
        }
    }

    @Override // p414v7.AbstractC11610o
    /* renamed from: i */
    public final void mo18857i(Object obj, int i8, Object obj2) {
        switch (this.f49221b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                AbstractC5444k.m9028h(arrayList, "<this>");
                arrayList.add(i8, obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                AbstractC5444k.m9028h(linkedHashSet, "<this>");
                linkedHashSet.add(obj2);
                break;
        }
    }
}
