;; Generated Code Do Not Modify
;; package org.allbinary.util

(ns ArrayUtil (:require-macros [JR]))

(JR/register 'ArrayUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ArrayUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :mathUtil nil)
    (JR/fset this :mathUtil (JR/scall 'MathUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ArrayUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ArrayUtil/jstatic_instance)))

    
(defn jm_copyOf_2 [this p_original p_newLength]
  (let [ l_original (volatile! p_original) l_newLength (volatile! p_newLength)]
        (JR/invoke this :jm_copyOfType_3 @l_original @l_newLength (JR/class-name @l_original))))
(JR/signature 'ArrayUtil :jm_copyOf_2 "[Ljava/lang/Object;I" 'jm_copyOf_2)

    
(defn jm_copyOfType_3 [this p_original p_newLength p_newType]
  (let [ l_original (volatile! p_original) l_newLength (volatile! p_newLength) l_newType (volatile! p_newType) l_copy (volatile! nil)]
        (vreset! l_copy (JR/anew "Object" 1 @l_newLength))
        (JR/arraycopy @l_original 0 @l_copy 0 (JR/invoke (JR/fget this :mathUtil) :jm_min_2 (JR/alen @l_original) @l_newLength))
        @l_copy))
(JR/signature 'ArrayUtil :jm_copyOfType_3 "[Ljava/lang/Object;ILjava/lang/Class;" 'jm_copyOfType_3)

    
(defn jm_copyOfbyte_2 [this p_original p_newLength]
  (let [ l_original (volatile! p_original) l_newLength (volatile! p_newLength) l_copy (volatile! nil)]
        (vreset! l_copy (JR/anew "BYTE" 1 @l_newLength))
        (JR/arraycopy @l_original 0 @l_copy 0 (JR/invoke (JR/fget this :mathUtil) :jm_min_2 (JR/alen @l_original) @l_newLength))
        @l_copy))
(JR/signature 'ArrayUtil :jm_copyOfbyte_2 "[BI" 'jm_copyOfbyte_2)

    
(defn jm_copyOfshort_2 [this p_original p_newLength]
  (let [ l_original (volatile! p_original) l_newLength (volatile! p_newLength) l_copy (volatile! nil)]
        (vreset! l_copy (JR/anew "SHORT" 1 @l_newLength))
        (JR/arraycopy @l_original 0 @l_copy 0 (JR/invoke (JR/fget this :mathUtil) :jm_min_2 (JR/alen @l_original) @l_newLength))
        @l_copy))
(JR/signature 'ArrayUtil :jm_copyOfshort_2 "[SI" 'jm_copyOfshort_2)

    
(defn jm_copyOfint_2 [this p_original p_newLength]
  (let [ l_original (volatile! p_original) l_newLength (volatile! p_newLength) l_copy (volatile! nil)]
        (vreset! l_copy (JR/anew "INT" 1 @l_newLength))
        (JR/arraycopy @l_original 0 @l_copy 0 (JR/invoke (JR/fget this :mathUtil) :jm_min_2 (JR/alen @l_original) @l_newLength))
        @l_copy))
(JR/signature 'ArrayUtil :jm_copyOfint_2 "[II" 'jm_copyOfint_2)

    
(defn jm_copyOflong_2 [this p_original p_newLength]
  (let [ l_original (volatile! p_original) l_newLength (volatile! p_newLength) l_copy (volatile! nil)]
        (vreset! l_copy (JR/anew "LONG" 1 @l_newLength))
        (JR/arraycopy @l_original 0 @l_copy 0 (JR/invoke (JR/fget this :mathUtil) :jm_min_2 (JR/alen @l_original) @l_newLength))
        @l_copy))
(JR/signature 'ArrayUtil :jm_copyOflong_2 "[JI" 'jm_copyOflong_2)

    
(defn jm_copyOfchar_2 [this p_original p_newLength]
  (let [ l_original (volatile! p_original) l_newLength (volatile! p_newLength) l_copy (volatile! nil)]
        (vreset! l_copy (JR/anew "CHAR" 1 @l_newLength))
        (JR/arraycopy @l_original 0 @l_copy 0 (JR/invoke (JR/fget this :mathUtil) :jm_min_2 (JR/alen @l_original) @l_newLength))
        @l_copy))
(JR/signature 'ArrayUtil :jm_copyOfchar_2 "[CI" 'jm_copyOfchar_2)

    
(defn jm_copyOffloat_2 [this p_original p_newLength]
  (let [ l_original (volatile! p_original) l_newLength (volatile! p_newLength) l_copy (volatile! nil)]
        (vreset! l_copy (JR/anew "FLOAT" 1 @l_newLength))
        (JR/arraycopy @l_original 0 @l_copy 0 (JR/invoke (JR/fget this :mathUtil) :jm_min_2 (JR/alen @l_original) @l_newLength))
        @l_copy))
(JR/signature 'ArrayUtil :jm_copyOffloat_2 "[FI" 'jm_copyOffloat_2)

    
(defn jm_copyOfdouble_2 [this p_original p_newLength]
  (let [ l_original (volatile! p_original) l_newLength (volatile! p_newLength) l_copy (volatile! nil)]
        (vreset! l_copy (JR/anew "DOUBLE" 1 @l_newLength))
        (JR/arraycopy @l_original 0 @l_copy 0 (JR/invoke (JR/fget this :mathUtil) :jm_min_2 (JR/alen @l_original) @l_newLength))
        @l_copy))
(JR/signature 'ArrayUtil :jm_copyOfdouble_2 "[DI" 'jm_copyOfdouble_2)

    
(defn jm_copyOfboolean_2 [this p_original p_newLength]
  (let [ l_original (volatile! p_original) l_newLength (volatile! p_newLength) l_copy (volatile! nil)]
        (vreset! l_copy (JR/anew "BOOLEAN" 1 @l_newLength))
        (JR/arraycopy @l_original 0 @l_copy 0 (JR/invoke (JR/fget this :mathUtil) :jm_min_2 (JR/alen @l_original) @l_newLength))
        @l_copy))
(JR/signature 'ArrayUtil :jm_copyOfboolean_2 "[ZI" 'jm_copyOfboolean_2)

    
(defn jm_reverse_1 [this p_intArray]
  (let [ l_intArray (volatile! p_intArray) l_length (volatile! nil) l_temp (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_length (int (JR/unchecked-subtract (JR/alen @l_intArray) 1)))
        (vreset! l_temp 0)
        (vreset! l_size (JR/idiv @l_length 2))
        (do (vreset! l_index 0)
            (JR/jfor false false (<= @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_temp (JR/aget* @l_intArray @l_index))
            (JR/aset* @l_intArray @l_index (JR/aget* @l_intArray (int (JR/unchecked-subtract @l_length @l_index))))
            (JR/aset* @l_intArray (int (JR/unchecked-subtract @l_length @l_index)) @l_temp)))))
(JR/signature 'ArrayUtil :jm_reverse_1 "[I" 'jm_reverse_1)

    
(defn jm_flip_3 [this p_intArray p_width p_height]
  (let [ l_intArray (volatile! p_intArray) l_width (volatile! p_width) l_height (volatile! p_height) l_length (volatile! nil) l_temp (volatile! nil) l_index (volatile! nil) l_rowIndex (volatile! nil) l_x (volatile! nil) l_y (volatile! nil)]
        (vreset! l_length (int (JR/unchecked-subtract @l_height 1)))
        (vreset! l_temp 0)
        (vreset! l_index 0)
        (vreset! l_rowIndex 0)
        (do (vreset! l_y 0)
            (JR/jfor false false (<= @l_y (JR/idiv @l_length 2)) (do (JR/vinc l_y 1 :int false))
            (do (vreset! l_x 0)
                (JR/jfor false false (< @l_x @l_width) (do (JR/vinc l_x 1 :int false))
                (vreset! l_rowIndex (JR/imul (int (JR/unchecked-subtract @l_length @l_y)) @l_width))
                (vreset! l_index (int (JR/unchecked-add @l_x (JR/imul @l_y @l_width))))
                (vreset! l_temp (JR/aget* @l_intArray @l_index))
                (JR/aset* @l_intArray @l_index (JR/aget* @l_intArray (int (JR/unchecked-add @l_rowIndex @l_x))))
                (JR/aset* @l_intArray (int (JR/unchecked-add @l_rowIndex @l_x)) @l_temp)))))))
(JR/signature 'ArrayUtil :jm_flip_3 "[III" 'jm_flip_3)

    
(defn jm_toStringFromTwoDimensionaArray_1 [this p_twoDimensionalIntArray]
  (let [ l_twoDimensionalIntArray (volatile! p_twoDimensionalIntArray) l_stringBuffer (volatile! nil) l_commonSeps (volatile! nil) l_endIndex (volatile! nil) l_endIndex2 (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (vreset! l_endIndex (JR/alen @l_twoDimensionalIntArray))
        (vreset! l_endIndex2 (JR/alen (JR/aget* @l_twoDimensionalIntArray 0)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_endIndex) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :BRACE_OPEN))
            (do (vreset! l_index2 0)
                (JR/jfor false false (< @l_index2 @l_endIndex2) (do (JR/vinc l_index2 1 :int false))
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/i32 (JR/aget* (JR/aget* @l_twoDimensionalIntArray @l_index) @l_index2)))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :COMMA_SEP))))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :BRACE_CLOSE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :NEW_LINE))))
        (JR/to-string-of @l_stringBuffer)))
(JR/signature 'ArrayUtil :jm_toStringFromTwoDimensionaArray_1 "[[I" 'jm_toStringFromTwoDimensionaArray_1)

    
(defn jm_toStringFromObjectArray_1 [this p_objectArray]
  (let [ l_objectArray (volatile! p_objectArray) l_stringBuffer (volatile! nil) l_commonSeps (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_objectArray)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 (JR/aget* @l_objectArray @l_index)))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :COMMA_SEP))))
        (JR/to-string-of @l_stringBuffer)))
(JR/signature 'ArrayUtil :jm_toStringFromObjectArray_1 "[Ljava/lang/Object;" 'jm_toStringFromObjectArray_1)

    
(defn jm_toStringFromByteArray_1 [this p_byteArray]
  (let [ l_byteArray (volatile! p_byteArray) l_stringBuffer (volatile! nil) l_commonSeps (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_byteArray)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_stringBuffer :jm_appendbyte_1 (JR/aget* @l_byteArray @l_index))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :COMMA_SEP))))
        (JR/to-string-of @l_stringBuffer)))
(JR/signature 'ArrayUtil :jm_toStringFromByteArray_1 "[B" 'jm_toStringFromByteArray_1)



