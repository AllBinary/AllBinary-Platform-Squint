;; 
;; To change this license header, choose License Headers in Project Properties. 
;; To change this template file, choose Tools | Templates 
;; and open the template in the editor.  
;; Generated Code Do Not Modify
;; package org.allbinary.input.automation.actions.script

(ns JTreeInterfaceFactory (:require-macros [JR]))

(JR/register 'JTreeInterfaceFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (JTreeInterfaceFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :jTreeInterface nil)
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'JTreeInterfaceFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (JTreeInterfaceFactory/jstatic_instance)))

    
(defn jm_set_1 [this p_jTreeInterface]
  (let [ l_jTreeInterface (volatile! p_jTreeInterface)]
        (JR/fset this :jTreeInterface @l_jTreeInterface)))
(JR/signature 'JTreeInterfaceFactory :jm_set_1 "Lorg/allbinary/input/automation/actions/script/JTreeInterface;" 'jm_set_1)

    
(defn jm_getJTreeInterface_0 [this]
  (let []
        (JR/fget this :jTreeInterface)))



