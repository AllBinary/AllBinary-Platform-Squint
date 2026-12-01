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
;; package admin.tags

(ns ParentInventoryTagHelper (:require-macros [JR]))

(JR/register 'ParentInventoryTagHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ParentInventoryTagHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ParentInventoryTagHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ParentInventoryTagHelper/jstatic_instance)))

    
(defn jm_isValid_2 [this p_tagClass p_parentTag]
  (let [ l_tagClass (volatile! p_tagClass) l_parentTag (volatile! p_parentTag) l_stringBuffer (volatile! nil)]
        (if (nil? @l_parentTag)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Must have parent tag.")))
            (if (not (JR/instance-of @l_parentTag 'HelperTag))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Must have at least a ")
            (JR/invoke @l_stringBuffer :jm_append_1 "tags.HelperTag")
            (JR/invoke @l_stringBuffer :jm_append_1 " as parent")
            (JR/invoke @l_stringBuffer :jm_append_1 "and not: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name @l_parentTag))
            (JR/jthrow (JR/jvm-new java.lang.Exception (JR/to-string-of @l_stringBuffer))))))))
(JR/signature 'ParentInventoryTagHelper :jm_isValid_2 "Ljava/lang/Object;Ljavax/servlet/jsp/tagext/Tag;" 'jm_isValid_2)



