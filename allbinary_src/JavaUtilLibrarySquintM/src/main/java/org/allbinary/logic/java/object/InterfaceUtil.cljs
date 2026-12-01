;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.logic.java.anyType

(ns InterfaceUtil (:require-macros [JR]))

(JR/register 'InterfaceUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InterfaceUtil)] (jinit_0 o) o))

    
(defn jm_viewAll_2 [p_myClass p_lineBreak]
  (let [this nil l_myClass (volatile! p_myClass) l_lineBreak (volatile! p_lineBreak) l_stringBuffer (volatile! nil) l_interfaces (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_interfaces (JR/invoke @l_myClass :jm_getInterfaces_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)
        (JR/invoke @l_stringBuffer :jm_append_1 "Interfaces: ")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_interfaces)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_stringBuffer :jm_append_1 "Interface: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/aget* @l_interfaces @l_index) :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_getClass_2 [p_interfaceName p_interfaces]
  (let [this nil l_interfaceName (volatile! p_interfaceName) l_interfaces (volatile! p_interfaces) l_index (volatile! nil)](JR/method
        (if (and (and (some? @l_interfaceName) (some? @l_interfaces)) (> (JR/alen @l_interfaces) 0))
            (do
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_interfaces)) (do (JR/vinc l_index 1 :int false))
                (if (>= (JR/invoke (JR/invoke (JR/aget* @l_interfaces @l_index) :jm_getName_0) :jm_indexOf_1 @l_interfaceName) 0)
                    (do
                    (JR/jreturn (JR/aget* @l_interfaces @l_index))))))))
        nil)))

    
(defn jm_isImplemented_2_oLjava_lang_Class_Ljava_lang_Object_ [p_clazz p_anyType]
  (let [this nil l_clazz (volatile! p_clazz) l_anyType (volatile! p_anyType) l_classes (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_classes (JR/invoke (JR/class-name @l_anyType) :jm_getInterfaces_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_classes)) (do (JR/vinc l_index 1 :int false))
            (if (== (JR/invoke (JR/invoke @l_clazz :jm_getName_0) :jm_compareTo_1 (JR/invoke (JR/aget* @l_classes @l_index) :jm_getName_0)) 0)
                (do
                (JR/jreturn true)))))
        false)))

(declare jm_isImplemented_2_oLjava_lang_Class_Ljava_lang_Object_ jm_isImplemented_2_oLjava_lang_String_Ljava_lang_Object_)
(defn jm_isImplemented_2 [& jargs]
  (JR/overload "jm_isImplemented_2" [["Ljava/lang/Class;Ljava/lang/Object;" jm_isImplemented_2_oLjava_lang_Class_Ljava_lang_Object_]["Ljava/lang/String;Ljava/lang/Object;" jm_isImplemented_2_oLjava_lang_String_Ljava_lang_Object_]] jargs jargs))

    
(defn jm_isImplemented_2_oLjava_lang_String_Ljava_lang_Object_ [p_className p_anyType]
  (let [this nil l_className (volatile! p_className) l_anyType (volatile! p_anyType) l_classes (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_classes (JR/invoke (JR/class-name @l_anyType) :jm_getInterfaces_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_classes)) (do (JR/vinc l_index 1 :int false))
            (if (== (JR/invoke (JR/invoke (JR/aget* @l_classes @l_index) :jm_getName_0) :jm_indexOf_1 @l_className) 0)
                (do
                (JR/jreturn true)))))
        false)))

    
(defn jm_isImplementedView_2 [p_clazz p_anyType]
  (let [this nil l_clazz (volatile! p_clazz) l_anyType (volatile! p_anyType) l_stringBuffer (volatile! nil) l_classes (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_classes (JR/invoke (JR/class-name @l_anyType) :jm_getInterfaces_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "isImplementedView: \n")
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_classes)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_clazz :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " should be = ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/aget* @l_classes @l_index) :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/aget* @l_classes @l_index) :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))))
        (JR/to-string-of @l_stringBuffer)))



