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
;; package org.allbinary.data.tree.dom

(ns BasicErrorNodeUtil (:require-macros [JR]))

(JR/register 'BasicErrorNodeUtil nil '[])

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
  (let [o (JR/alloc 'BasicErrorNodeUtil)] (jinit_0 o) o))

    
(defn jm_get_2 [p_document p_errorText]
  (let [this nil l_document (volatile! p_document) l_errorText (volatile! p_errorText) l_node (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'ErrorData :jm_getInstance_0) :NAME)))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'ErrorData :jm_getInstance_0) :TEXT) @l_errorText))
            (JR/jreturn @l_node))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow (JR/jvm-new java.lang.Exception "Error Node Creation Failure"))) :else (throw jt))))))))



