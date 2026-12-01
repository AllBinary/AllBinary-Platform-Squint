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
;; package org.allbinary.business.user.commerce.inventory.item.download

(ns DownloadItemData (:require-macros [JR]))

(JR/register 'DownloadItemData nil '[])

(def jsv_NAME (atom nil))
(def jsv_ID (atom nil))
(def jsv_SYSTEM (atom nil))
(def jsv_PLATFORM (atom nil))
(def jsv_SPECIAL_NAME (atom nil))
(def jsv_VERSION (atom nil))
(def jsv_CHANGES (atom nil))
(def jsv_LICENSE_FILE (atom nil))
(def jsv_FILE (atom nil))
(def jsv_EXTRA_FILES (atom nil))
(def jsv_SIZE (atom nil))
(def jsv_VALID_TIME (atom nil))
(def jsv_VALID_TIME_YEARS (atom nil))
(def jsv_VALID_TIME_MONTHS (atom nil))
(def jsv_VALID_TIME_DAYS (atom nil))
(def jsv_VALID_TIME_HOURS (atom nil))
(def jsv_VALID_TIME_MINUTES (atom nil))
(def jsv_VALID_TIME_SECONDS (atom nil))
(def jsv_RETRIES (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_ID [] (JR/ensure-init jclinit-state jclinit) @jsv_ID)
(defn jstatic_set_ID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ID v))
(defn jstatic_SYSTEM [] (JR/ensure-init jclinit-state jclinit) @jsv_SYSTEM)
(defn jstatic_set_SYSTEM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SYSTEM v))
(defn jstatic_PLATFORM [] (JR/ensure-init jclinit-state jclinit) @jsv_PLATFORM)
(defn jstatic_set_PLATFORM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PLATFORM v))
(defn jstatic_SPECIAL_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_SPECIAL_NAME)
(defn jstatic_set_SPECIAL_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SPECIAL_NAME v))
(defn jstatic_VERSION [] (JR/ensure-init jclinit-state jclinit) @jsv_VERSION)
(defn jstatic_set_VERSION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VERSION v))
(defn jstatic_CHANGES [] (JR/ensure-init jclinit-state jclinit) @jsv_CHANGES)
(defn jstatic_set_CHANGES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CHANGES v))
(defn jstatic_LICENSE_FILE [] (JR/ensure-init jclinit-state jclinit) @jsv_LICENSE_FILE)
(defn jstatic_set_LICENSE_FILE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LICENSE_FILE v))
(defn jstatic_FILE [] (JR/ensure-init jclinit-state jclinit) @jsv_FILE)
(defn jstatic_set_FILE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FILE v))
(defn jstatic_EXTRA_FILES [] (JR/ensure-init jclinit-state jclinit) @jsv_EXTRA_FILES)
(defn jstatic_set_EXTRA_FILES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_EXTRA_FILES v))
(defn jstatic_SIZE [] (JR/ensure-init jclinit-state jclinit) @jsv_SIZE)
(defn jstatic_set_SIZE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SIZE v))
(defn jstatic_VALID_TIME [] (JR/ensure-init jclinit-state jclinit) @jsv_VALID_TIME)
(defn jstatic_set_VALID_TIME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VALID_TIME v))
(defn jstatic_VALID_TIME_YEARS [] (JR/ensure-init jclinit-state jclinit) @jsv_VALID_TIME_YEARS)
(defn jstatic_set_VALID_TIME_YEARS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VALID_TIME_YEARS v))
(defn jstatic_VALID_TIME_MONTHS [] (JR/ensure-init jclinit-state jclinit) @jsv_VALID_TIME_MONTHS)
(defn jstatic_set_VALID_TIME_MONTHS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VALID_TIME_MONTHS v))
(defn jstatic_VALID_TIME_DAYS [] (JR/ensure-init jclinit-state jclinit) @jsv_VALID_TIME_DAYS)
(defn jstatic_set_VALID_TIME_DAYS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VALID_TIME_DAYS v))
(defn jstatic_VALID_TIME_HOURS [] (JR/ensure-init jclinit-state jclinit) @jsv_VALID_TIME_HOURS)
(defn jstatic_set_VALID_TIME_HOURS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VALID_TIME_HOURS v))
(defn jstatic_VALID_TIME_MINUTES [] (JR/ensure-init jclinit-state jclinit) @jsv_VALID_TIME_MINUTES)
(defn jstatic_set_VALID_TIME_MINUTES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VALID_TIME_MINUTES v))
(defn jstatic_VALID_TIME_SECONDS [] (JR/ensure-init jclinit-state jclinit) @jsv_VALID_TIME_SECONDS)
(defn jstatic_set_VALID_TIME_SECONDS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VALID_TIME_SECONDS v))
(defn jstatic_RETRIES [] (JR/ensure-init jclinit-state jclinit) @jsv_RETRIES)
(defn jstatic_set_RETRIES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_RETRIES v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "DOWNLOADITEM_NAME")
    (reset! jsv_ID "DOWNLOADITEM_ID")
    (reset! jsv_SYSTEM "DOWNLOADITEM_SYSTEM")
    (reset! jsv_PLATFORM "DOWNLOADITEM_PLATFORM")
    (reset! jsv_SPECIAL_NAME "DOWNLOADITEM_SPECIAL_NAME")
    (reset! jsv_VERSION "DOWNLOADITEM_VERSION")
    (reset! jsv_CHANGES "DOWNLOADITEM_CHANGES")
    (reset! jsv_LICENSE_FILE "DOWNLOADITEM_LICENSE_FILE")
    (reset! jsv_FILE "DOWNLOADITEM_FILE")
    (reset! jsv_EXTRA_FILES "DOWNLOADITEM_EXTRA_FILES")
    (reset! jsv_SIZE "DOWNLOADITEM_SIZE")
    (reset! jsv_VALID_TIME "DOWNLOADITEM_VALID_TIME")
    (reset! jsv_VALID_TIME_YEARS "DOWNLOADITEM_VALID_TIME_YEAR")
    (reset! jsv_VALID_TIME_MONTHS "DOWNLOADITEM_VALID_TIME_MONTH")
    (reset! jsv_VALID_TIME_DAYS "DOWNLOADITEM_VALID_TIME_DAY")
    (reset! jsv_VALID_TIME_HOURS "DOWNLOADITEM_VALID_TIME_HOUR")
    (reset! jsv_VALID_TIME_MINUTES "DOWNLOADITEM_VALID_TIME_MINUTES")
    (reset! jsv_VALID_TIME_SECONDS "DOWNLOADITEM_VALID_TIME_SECONDS")
    (reset! jsv_RETRIES "DOWNLOADITEM_RETRIES")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'DownloadItemData)] (jinit_0 o) o))



