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
;; package org.allbinary.logic.java.anyType.clazz

(ns ClassUtil (:require-macros [JR]))

(JR/register 'ClassUtil nil '[])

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
  (let [o (JR/alloc 'ClassUtil)] (jinit_0 o) o))

    
(defn jm_viewAll_2_oLjava_lang_Object_Ljava_lang_String_ [p_anyType p_lineBreak]
  (let [this nil l_anyType (volatile! p_anyType) l_lineBreak (volatile! p_lineBreak)]
        (if (some? @l_anyType)
            (do
            (ClassUtil/jm_viewAll_2 (JR/class-name @l_anyType) @l_lineBreak))
            (do
            "Object Null"))))

(declare jm_viewAll_2_oLjava_lang_Object_Ljava_lang_String_ jm_viewAll_2_oLjava_lang_Class_Ljava_lang_String_)
(defn jm_viewAll_2 [& jargs]
  (JR/overload "jm_viewAll_2" [["Ljava/lang/Object;Ljava/lang/String;" jm_viewAll_2_oLjava_lang_Object_Ljava_lang_String_]["Ljava/lang/Class;Ljava/lang/String;" jm_viewAll_2_oLjava_lang_Class_Ljava_lang_String_]] jargs jargs))

    
(defn jm_viewAll_2_oLjava_lang_Class_Ljava_lang_String_ [p_myClass p_lineBreak]
  (let [this nil l_myClass (volatile! p_myClass) l_lineBreak (volatile! p_lineBreak) l_stringBuffer (volatile! nil) l_classes (volatile! nil) l_index (volatile! nil)]
        (if (some? @l_myClass)
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (vreset! l_classes (JR/invoke @l_myClass :jm_getClasses_0))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)
            (JR/invoke @l_stringBuffer :jm_append_1 "Class: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_myClass :jm_getName_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " uses ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/alen @l_classes))
            (JR/invoke @l_stringBuffer :jm_append_1 " other classes")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)
            (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)
            (JR/invoke @l_stringBuffer :jm_append_1 "Classes: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_classes)) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_stringBuffer :jm_append_1 "Class: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/aget* @l_classes @l_index) :jm_getName_0))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'InterfaceUtil :jm_viewAll_2 @l_myClass @l_lineBreak))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'ConstructorUtil :jm_viewAll_2 @l_myClass @l_lineBreak))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_lineBreak)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'MethodUtil :jm_viewAll_2 @l_myClass @l_lineBreak))
            (JR/to-string-of @l_stringBuffer))
            (do
            "Class Null"))))



