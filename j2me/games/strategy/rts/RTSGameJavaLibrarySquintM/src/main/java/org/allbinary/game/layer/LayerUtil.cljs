;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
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
;; package org.allbinary.game.layer

(ns LayerUtil (:require-macros [JR]))

(JR/register 'LayerUtil nil '[])

(def jsv_HASHTABLE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_HASHTABLE [] (JR/ensure-init jclinit-state jclinit) @jsv_HASHTABLE)
(defn jstatic_set_HASHTABLE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_HASHTABLE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_HASHTABLE "Hashtable: ")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'LayerUtil)] (jinit_0 o) o))

    
(defn jm_toString_4 [p_hashtable p_x p_y p_z]
  (let [this nil l_hashtable (volatile! p_hashtable) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z) l_commonSeps (volatile! nil) l_positionStrings (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (vreset! l_positionStrings (JR/scall 'PositionStrings :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (LayerUtil/jstatic_HASHTABLE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_hashtable))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_positionStrings :X_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_x)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_positionStrings :Y_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_y)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_positionStrings :Z_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 @l_z)
        (JR/to-string-of @l_stringBuffer)))



