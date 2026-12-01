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
;; package org.allbinary.business.init.db

(ns StaticPagesDbInitInfo (:require-macros [JR]))

(JR/register 'StaticPagesDbInitInfo 'DbInitInfo '[])

(def jsv_INITFILE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_INITFILE [] (JR/ensure-init jclinit-state jclinit) @jsv_INITFILE)
(defn jstatic_set_INITFILE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INITFILE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_INITFILE "staticpagesbinitdata.dat")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
        (DbInitInfo/jinit_2 this (StaticPagesDbInitInfo/jstatic_INITFILE) true) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StaticPagesDbInitInfo)] (jinit_0 o) o))

    
(defn jinit_1 [this p_read]
  (let [ l_read (volatile! p_read)]
        (DbInitInfo/jinit_2 this (StaticPagesDbInitInfo/jstatic_INITFILE) @l_read) (jinitfields this))
  this)

(defn jnew_1 [p_read ]
  (let [o (JR/alloc 'StaticPagesDbInitInfo)] (jinit_1 o p_read) o))



