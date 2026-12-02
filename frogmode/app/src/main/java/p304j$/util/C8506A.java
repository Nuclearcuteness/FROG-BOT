package p304j$.util;

import java.util.Collection;
import java.util.Comparator;
import java.util.SortedSet;

/* renamed from: j$.util.A */
/* loaded from: classes2.dex */
public final class C8506A extends C8532a0 {

    /* renamed from: f */
    public final /* synthetic */ SortedSet f36387f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8506A(SortedSet sortedSet, Collection collection) {
        super(collection, 21);
        this.f36387f = sortedSet;
    }

    @Override // p304j$.util.C8532a0, p304j$.util.Spliterator
    public final Comparator getComparator() {
        return this.f36387f.comparator();
    }
}
