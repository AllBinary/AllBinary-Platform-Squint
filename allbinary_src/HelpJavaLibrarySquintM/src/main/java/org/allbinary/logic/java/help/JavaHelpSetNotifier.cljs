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
;; package org.allbinary.logic.java.help

(ns JavaHelpSetNotifier (:require-macros [JR]))

(JR/register 'JavaHelpSetNotifier nil '[])

(def jsv_vector (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_vector [] (JR/ensure-init jclinit-state jclinit) @jsv_vector)
(defn jstatic_set_vector [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_vector v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_vector (BasicArrayListD/jnew_0))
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
  (let [o (JR/alloc 'JavaHelpSetNotifier)] (jinit_0 o) o))

    
(defn jm_get_0 []
  (let [this nil]
        (JavaHelpSetNotifier/jstatic_vector)))

    
(defn jm_isNotified_1 [p_helpSet]
  (let [this nil l_helpSet (volatile! p_helpSet) l_isNotified (volatile! nil) l_url (volatile! nil) l_size (volatile! nil) l_urlArray (volatile! nil) l_nextURL (volatile! nil) l_i (volatile! nil)]
        (vreset! l_isNotified false)
        (vreset! l_url (JR/invoke @l_helpSet :jm_getHelpSetURL_0))
        (vreset! l_size (JR/invoke (JavaHelpSetNotifier/jstatic_vector) :jm_size_0))
        (vreset! l_urlArray (JR/invoke (JavaHelpSetNotifier/jstatic_vector) :jm_toArray_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_nextURL (JR/aget* @l_urlArray @l_i))
            (if (== (JR/invoke (JR/to-string-of @l_url) :jm_compareTo_1 (JR/to-string-of @l_nextURL)) 0)
                (do
                (vreset! l_isNotified true)))))
        (JR/invoke (JavaHelpSetNotifier/jstatic_vector) :jm_add_1 @l_url)
        @l_isNotified))



