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
;; package org.allbinary.business.user.commerce.inventory.item.permission

(ns PermissionItemData (:require-macros [JR]))

(JR/register 'PermissionItemData nil '[])

(def jsv_WHO (atom nil))
(def jsv_WHAT (atom nil))
(def jsv_TYPE (atom nil))
(def jsv_START_TIME (atom nil))
(def jsv_END_TIME (atom nil))
(def jsv_REMOTE_ADDR (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_WHO [] (JR/ensure-init jclinit-state jclinit) @jsv_WHO)
(defn jstatic_set_WHO [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_WHO v))
(defn jstatic_WHAT [] (JR/ensure-init jclinit-state jclinit) @jsv_WHAT)
(defn jstatic_set_WHAT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_WHAT v))
(defn jstatic_TYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_TYPE)
(defn jstatic_set_TYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TYPE v))
(defn jstatic_START_TIME [] (JR/ensure-init jclinit-state jclinit) @jsv_START_TIME)
(defn jstatic_set_START_TIME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_START_TIME v))
(defn jstatic_END_TIME [] (JR/ensure-init jclinit-state jclinit) @jsv_END_TIME)
(defn jstatic_set_END_TIME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_END_TIME v))
(defn jstatic_REMOTE_ADDR [] (JR/ensure-init jclinit-state jclinit) @jsv_REMOTE_ADDR)
(defn jstatic_set_REMOTE_ADDR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_REMOTE_ADDR v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_WHO "PERMISSIONSITEM_WHO")
    (reset! jsv_WHAT "PERMISSIONSITEM_WHAT")
    (reset! jsv_TYPE "PERMISSIONSITEM_TYPE")
    (reset! jsv_START_TIME "PERMISSIONSITEM_START_TIME")
    (reset! jsv_END_TIME "PERMISSIONSITEM_END_TIME")
    (reset! jsv_REMOTE_ADDR "PERMISSIONSITEM_REMOTE_ADDR")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PermissionItemData)] (jinit_0 o) o))



