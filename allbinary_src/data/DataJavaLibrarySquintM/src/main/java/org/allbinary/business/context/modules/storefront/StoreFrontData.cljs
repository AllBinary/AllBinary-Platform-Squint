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
;; package org.allbinary.business.context.modules.storefront

(ns StoreFrontData (:require-macros [JR]))

(JR/register 'StoreFrontData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (StoreFrontData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :CANCEL nil)
  (JR/fdefault this :SELECT nil)
  (JR/fdefault this :INSTALL nil)
  (JR/fdefault this :INSTALL_COMPLETE nil)
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :CURRENTHOSTNAME nil)
  (JR/fdefault this :CURRENTHOSTNAMEPATH nil)
  (JR/fdefault this :CURRENTHOMEHOSTNAME nil)
  (JR/fdefault this :CURRENTHOMEHOSTNAMEPATH nil)
  (JR/fdefault this :HOMEHOSTNAME nil)
  (JR/fdefault this :HOMEHOSTNAMEPATH nil)
  (JR/fdefault this :HOSTNAME nil)
  (JR/fdefault this :HOSTNAMEPATH nil)
  (JR/fdefault this :TESTHOMEHOSTNAME nil)
  (JR/fdefault this :TESTHOMEHOSTNAMEPATH nil)
  (JR/fdefault this :TESTHOSTNAME nil)
  (JR/fdefault this :TESTHOSTNAMEPATH nil)
  (JR/fdefault this :IMAGEPATH nil)
  (JR/fdefault this :STATICPATH nil)
  (JR/fdefault this :CATEGORYPATH nil)
  (JR/fdefault this :INVENTORYCONTROL nil)
  (JR/fdefault this :CONFIGURATION nil)
  (JR/fdefault this :SUBSTORES nil)
  (JR/fdefault this :TAGLOCATION nil)
  (JR/fdefault this :PACKAGELOCATION nil)
  (JR/fdefault this :FTP nil)
  (JR/fdefault this :FTPPATH nil)
  (JR/fdefault this :FTPUSERNAME nil)
  (JR/fdefault this :FTPPASSWORD nil)
  (JR/fdefault this :TESTFTP nil)
  (JR/fdefault this :TESTFTPPATH nil)
  (JR/fdefault this :TESTFTPUSERNAME nil)
  (JR/fdefault this :TESTFTPPASSWORD nil)
  (JR/fdefault this :SELECTSTORENAME nil)
    (JR/fset this :CANCEL "Cancel Store Front")
    (JR/fset this :SELECT "Select Store Front")
    (JR/fset this :INSTALL "Install Store Front")
    (JR/fset this :INSTALL_COMPLETE "Install Store Front Complete")
    (JR/fset this :NAME "STOREFRONT_NAME")
    (JR/fset this :CURRENTHOSTNAME "STOREFRONT_CURRENTHOSTNAME")
    (JR/fset this :CURRENTHOSTNAMEPATH "STOREFRONT_CURRENTHOSTNAMEPATH")
    (JR/fset this :CURRENTHOMEHOSTNAME "STOREFRONT_CURRENTHOMEHOSTNAME")
    (JR/fset this :CURRENTHOMEHOSTNAMEPATH "STOREFRONT_CURRENTHOMEHOSTNAMEPATH")
    (JR/fset this :HOMEHOSTNAME "STOREFRONT_HOMEHOSTNAME")
    (JR/fset this :HOMEHOSTNAMEPATH "STOREFRONT_HOMEHOSTNAMEPATH")
    (JR/fset this :HOSTNAME "STOREFRONT_HOSTNAME")
    (JR/fset this :HOSTNAMEPATH "STOREFRONT_HOSTNAMEPATH")
    (JR/fset this :TESTHOMEHOSTNAME "STOREFRONT_TESTHOMEHOSTNAME")
    (JR/fset this :TESTHOMEHOSTNAMEPATH "STOREFRONT_TESTHOMEHOSTNAMEPATH")
    (JR/fset this :TESTHOSTNAME "STOREFRONT_TESTHOSTNAME")
    (JR/fset this :TESTHOSTNAMEPATH "STOREFRONT_TESTHOSTNAMEPATH")
    (JR/fset this :IMAGEPATH "STOREFRONT_IMAGEPATH")
    (JR/fset this :STATICPATH "STOREFRONT_STATICPATH")
    (JR/fset this :CATEGORYPATH "STOREFRONT_CATEGORYPATH")
    (JR/fset this :INVENTORYCONTROL "STOREFRONT_INVENTORYCONTROL")
    (JR/fset this :CONFIGURATION "STOREFRONT_CONFIGURATION")
    (JR/fset this :SUBSTORES "STOREFRONT_SUBSTORES")
    (JR/fset this :TAGLOCATION "STOREFRONT_TAGLOCATION")
    (JR/fset this :PACKAGELOCATION "STOREFRONT_PACKAGELOCATION")
    (JR/fset this :FTP "STOREFRONT_FTP")
    (JR/fset this :FTPPATH "STOREFRONT_FTPPATH")
    (JR/fset this :FTPUSERNAME "STOREFRONT_FTPUSERNAME")
    (JR/fset this :FTPPASSWORD "STOREFRONT_FTPPASSWORD")
    (JR/fset this :TESTFTP "STOREFRONT_TESTFTP")
    (JR/fset this :TESTFTPPATH "STOREFRONT_TESTFTPPATH")
    (JR/fset this :TESTFTPUSERNAME "STOREFRONT_TESTFTPUSERNAME")
    (JR/fset this :TESTFTPPASSWORD "STOREFRONT_TESTFTPPASSWORD")
    (JR/fset this :SELECTSTORENAME "STOREFRONT_SELECTSTORENAME")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'StoreFrontData)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (StoreFrontData/jstatic_instance)))



