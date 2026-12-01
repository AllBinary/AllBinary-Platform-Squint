;; Generated Code Do Not Modify
;; package org.allbinary.logic.communication.sql

(ns SqlStrings (:require-macros [JR]))

(JR/register 'SqlStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SqlStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :CREATE_DATABASE nil)
  (JR/fdefault this :DROP_TABLE nil)
  (JR/fdefault this :CREATE_TABLE nil)
  (JR/fdefault this :START nil)
  (JR/fdefault this :SELECT nil)
  (JR/fdefault this :FROM nil)
  (JR/fdefault this :SELECT_ALL nil)
  (JR/fdefault this :WHERE nil)
  (JR/fdefault this :AND nil)
  (JR/fdefault this :UPDATE nil)
  (JR/fdefault this :SET nil)
  (JR/fdefault this :SELECT_ALL_FROM nil)
  (JR/fdefault this :DELETE nil)
  (JR/fdefault this :LIKE_QUOTE nil)
  (JR/fdefault this :INSERT_INTO nil)
  (JR/fdefault this :VALUES nil)
  (JR/fdefault this :ORDER_BY nil)
  (JR/fdefault this :COUNT nil)
  (JR/fdefault this :ASC nil)
  (JR/fdefault this :DESC nil)
  (JR/fdefault this :PRIMARY_KEY nil)
  (JR/fdefault this :END nil)
  (JR/fdefault this :EQUAL_QUOTE nil)
  (JR/fdefault this :CLOSE_QUOTE nil)
  (JR/fdefault this :EQUAL_QUOTE_NO_SPACE nil)
  (JR/fdefault this :ESCAPE nil)
  (JR/fdefault this :DOUBLE_ESCAPE nil)
  (JR/fdefault this :MORE_THAN_QUOTE nil)
  (JR/fdefault this :LESS_THAN_QUOTE nil)
  (JR/fdefault this :SINGLE_QUOTE_COMMA_SEP nil)
  (JR/fdefault this :ID nil)
  (JR/fdefault this :SQL_STATEMENT_LABEL nil)
  (JR/fdefault this :COLUMN_VALUE nil)
  (JR/fdefault this :CREATE_RETURN nil)
  (JR/fdefault this :FIELD_VALUE nil)
    (JR/fset this :CREATE_DATABASE "CREATE DATABASE ")
    (JR/fset this :DROP_TABLE "DROP TABLE ")
    (JR/fset this :CREATE_TABLE "CREATE TABLE ")
    (JR/fset this :START " (")
    (JR/fset this :SELECT "SELECT ")
    (JR/fset this :FROM " FROM ")
    (JR/fset this :SELECT_ALL "SELECT *")
    (JR/fset this :WHERE " WHERE ")
    (JR/fset this :AND " AND ")
    (JR/fset this :UPDATE "UPDATE ")
    (JR/fset this :SET " SET ")
    (JR/fset this :SELECT_ALL_FROM (str (JR/s (JR/fget this :SELECT_ALL)) (JR/s (JR/fget this :FROM))))
    (JR/fset this :DELETE "DELETE")
    (JR/fset this :LIKE_QUOTE " LIKE \"")
    (JR/fset this :INSERT_INTO "INSERT INTO ")
    (JR/fset this :VALUES " VALUES ('")
    (JR/fset this :ORDER_BY "ORDER BY")
    (JR/fset this :COUNT "COUNT(")
    (JR/fset this :ASC "ASC")
    (JR/fset this :DESC "DESC")
    (JR/fset this :PRIMARY_KEY "PRIMARY KEY(")
    (JR/fset this :END ") )")
    (JR/fset this :EQUAL_QUOTE " = \"")
    (JR/fset this :CLOSE_QUOTE (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :QUOTE))
    (JR/fset this :EQUAL_QUOTE_NO_SPACE "=\"")
    (JR/fset this :ESCAPE "\\")
    (JR/fset this :DOUBLE_ESCAPE "\\\\")
    (JR/fset this :MORE_THAN_QUOTE " > \"")
    (JR/fset this :LESS_THAN_QUOTE " < \"")
    (JR/fset this :SINGLE_QUOTE_COMMA_SEP "','")
    (JR/fset this :ID "ID")
    (JR/fset this :SQL_STATEMENT_LABEL "SQL Statement: ")
    (JR/fset this :COLUMN_VALUE "\nColumn Value: ")
    (JR/fset this :CREATE_RETURN " Created Successfully")
    (JR/fset this :FIELD_VALUE "\nField Value: ")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SqlStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SqlStrings/jstatic_instance)))



