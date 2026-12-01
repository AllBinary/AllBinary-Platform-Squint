;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2026 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot 
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.util

(ns ABVector (:require-macros [JR]))

(JR/register 'ABVector 'java.util.Vector '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (JR/jsuper-init this 'java.util.Vector [])
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ABVector)] (jinit_0 o) o))

    
(defn jm_ensureCapacity_1 [this p_minCapacity]
  (let [ l_minCapacity (volatile! p_minCapacity)]
        (JR/invoke-super java.util.Vector this :jm_ensureCapacity_1 @l_minCapacity)))
(JR/signature 'ABVector :jm_ensureCapacity_1 "I" 'jm_ensureCapacity_1)

    
(defn jm_capacity_0 [this]
  (let []
        (JR/invoke-super java.util.Vector this :jm_capacity_0)))

    
(defn jm_size_0 [this]
  (let []
        (JR/invoke-super java.util.Vector this :jm_size_0)))

    
(defn jm_isEmpty_0 [this]
  (let []
        (JR/invoke-super java.util.Vector this :jm_isEmpty_0)))

    
(defn jm_contains_1 [this p_obj]
  (let [ l_obj (volatile! p_obj)]
        (JR/invoke-super java.util.Vector this :jm_contains_1 @l_obj)))
(JR/signature 'ABVector :jm_contains_1 "Ljava/lang/Object;" 'jm_contains_1)

    
(defn jm_indexOf_1 [this p_obj]
  (let [ l_obj (volatile! p_obj)]
        (JR/invoke-super java.util.Vector this :jm_indexOf_1 @l_obj)))
(JR/signature 'ABVector :jm_indexOf_1 "Ljava/lang/Object;" 'jm_indexOf_1)

    
(defn jm_lastIndexOf_1 [this p_obj]
  (let [ l_obj (volatile! p_obj)]
        (JR/invoke-super java.util.Vector this :jm_lastIndexOf_1 @l_obj)))
(JR/signature 'ABVector :jm_lastIndexOf_1 "Ljava/lang/Object;" 'jm_lastIndexOf_1)

    
(defn jm_elementAt_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke-super java.util.Vector this :jm_elementAt_1 @l_index)))
(JR/signature 'ABVector :jm_elementAt_1 "I" 'jm_elementAt_1)

    
(defn jm_firstElement_0 [this]
  (let []
        (JR/invoke-super java.util.Vector this :jm_firstElement_0)))

    
(defn jm_lastElement_0 [this]
  (let []
        (JR/invoke-super java.util.Vector this :jm_lastElement_0)))

    
(defn jm_setElementAt_2 [this p_obj p_index]
  (let [ l_obj (volatile! p_obj) l_index (volatile! p_index)]
        (JR/invoke-super java.util.Vector this :jm_setElementAt_2 @l_obj @l_index)))
(JR/signature 'ABVector :jm_setElementAt_2 "Lorg/allbinary/util/E;I" 'jm_setElementAt_2)

    
(defn jm_removeElementAt_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke-super java.util.Vector this :jm_removeElementAt_1 @l_index)))
(JR/signature 'ABVector :jm_removeElementAt_1 "I" 'jm_removeElementAt_1)

    
(defn jm_addElement_1 [this p_obj]
  (let [ l_obj (volatile! p_obj)]
        (JR/invoke-super java.util.Vector this :jm_addElement_1 @l_obj)))
(JR/signature 'ABVector :jm_addElement_1 "Lorg/allbinary/util/E;" 'jm_addElement_1)

    
(defn jm_insertElementAt_2 [this p_obj p_index]
  (let [ l_obj (volatile! p_obj) l_index (volatile! p_index)]
        (JR/invoke-super java.util.Vector this :jm_insertElementAt_2 @l_obj @l_index)))
(JR/signature 'ABVector :jm_insertElementAt_2 "Lorg/allbinary/util/E;I" 'jm_insertElementAt_2)

    
(defn jm_removeElement_1 [this p_obj]
  (let [ l_obj (volatile! p_obj)]
        (JR/invoke-super java.util.Vector this :jm_removeElement_1 @l_obj)))
(JR/signature 'ABVector :jm_removeElement_1 "Ljava/lang/Object;" 'jm_removeElement_1)

    
(defn jm_removeAllElements_0 [this]
  (let []
        (JR/invoke-super java.util.Vector this :jm_removeAllElements_0)))

    
(defn jm_clone_0 [this]
  (let []
        (JR/invoke-super java.util.Vector this :jm_clone_0)))

    
(defn jm_toArray_0 [this]
  (let []
        (JR/invoke-super java.util.Vector this :jm_toArray_0)))

    
(defn jm_set_2 [this p_index p_element]
  (let [ l_index (volatile! p_index) l_element (volatile! p_element)]
        (JR/invoke-super java.util.Vector this :jm_set_2 @l_index @l_element)))
(JR/signature 'ABVector :jm_set_2 "ILorg/allbinary/util/E;" 'jm_set_2)

    
(defn jm_add_1 [this p_element]
  (let [ l_element (volatile! p_element)]
        (JR/invoke-super java.util.Vector this :jm_add_1 @l_element)))
(JR/signature 'ABVector :jm_add_1 "Lorg/allbinary/util/E;" 'jm_add_1)

    
(defn jm_remove_1_oLjava_lang_Object_ [this p_obj]
  (let [ l_obj (volatile! p_obj)]
        (JR/invoke-super java.util.Vector this :jm_remove_1 @l_obj)))
(JR/signature 'ABVector :jm_remove_1 "Ljava/lang/Object;" 'jm_remove_1_oLjava_lang_Object_)

(declare jm_remove_1_oLjava_lang_Object_ jm_remove_1_oI)
(defn jm_remove_1 [& jargs]
  (JR/overload "jm_remove_1" [["Ljava/lang/Object;" jm_remove_1_oLjava_lang_Object_]["I" jm_remove_1_oI]] (rest jargs) jargs))

    
(defn jm_add_2 [this p_index p_element]
  (let [ l_index (volatile! p_index) l_element (volatile! p_element)]
        (JR/invoke-super java.util.Vector this :jm_add_2 @l_index @l_element)))
(JR/signature 'ABVector :jm_add_2 "ILorg/allbinary/util/E;" 'jm_add_2)

    
(defn jm_remove_1_oI [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke-super java.util.Vector this :jm_remove_1 @l_index)))
(JR/signature 'ABVector :jm_remove_1 "I" 'jm_remove_1_oI)

    
(defn jm_clear_0 [this]
  (let []
        (JR/invoke-super java.util.Vector this :jm_clear_0)))

    
(defn jm_equals_1 [this p_obj]
  (let [ l_obj (volatile! p_obj)]
        (JR/invoke-super java.util.Vector this :jm_equals_1 @l_obj)))
(JR/signature 'ABVector :jm_equals_1 "Ljava/lang/Object;" 'jm_equals_1)

    
(defn jm_hashCode_0 [this]
  (let []
        (JR/invoke-super java.util.Vector this :jm_hashCode_0)))

    
(defn jm_toString_0 [this]
  (let []
        (JR/invoke-super java.util.Vector this :jm_toString_0)))

    
(defn jm_removeRange_2 [this p_fromIndex p_toIndex]
  (let [ l_fromIndex (volatile! p_fromIndex) l_toIndex (volatile! p_toIndex)]
        (JR/invoke-super java.util.Vector this :jm_removeRange_2 @l_fromIndex @l_toIndex)))
(JR/signature 'ABVector :jm_removeRange_2 "II" 'jm_removeRange_2)



