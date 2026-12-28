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
;; package org.allbinary.business.category

(ns CategoryUtil (:require-macros [JR]))

(JR/register 'CategoryUtil nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (SynchObject/jnew_0))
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
  (let [o (JR/alloc 'CategoryUtil)] (jinit_0 o) o))

    
(defn jm_getPathLevel_1 [p_categoryPath]
  (let [this nil l_categoryPath p_categoryPath l_count (volatile! nil)](JR/method
        (JR/locking (CategoryUtil/jstatic_CLASS_LOCK_OBJECT)
            (vreset! l_count (JR/scall 'StringUtils :jm_countMatches_2 (JR/to-string-of l_categoryPath) (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR)))
            (JR/jreturn @l_count)))))

    
(defn jm_getNameFromNode_1 [p_node]
  (let [this nil l_node p_node l_attributes (volatile! nil) l_attrNode (volatile! nil) l_labelNode (volatile! nil)](JR/method
        (JR/locking (CategoryUtil/jstatic_CLASS_LOCK_OBJECT)
            (vreset! l_attributes (JR/invoke l_node :jm_getAttributes_0))
            (vreset! l_attrNode (JR/invoke @l_attributes :jm_getNamedItem_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :LABEL)))
            (if (some? @l_attrNode)
                (do
                (JR/jreturn (JR/invoke @l_attrNode :jm_getValue_0)))
                (do
                (vreset! l_labelNode (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :LABEL) (JR/invoke l_node :jm_getChildNodes_0)))
                (if (some? @l_labelNode)
                    (do
                    (JR/jreturn (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_labelNode))))))
            (JR/jreturn (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))))



